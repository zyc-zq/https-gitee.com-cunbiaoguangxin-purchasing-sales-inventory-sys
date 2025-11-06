package com.zeroone.star.purchase.service.impl;

import com.zeroone.star.project.dto.j3.purchase.PurchaseAuditDTO;
import com.zeroone.star.project.dto.j3.purchase.PurchaseBuyInfoDTO;
import com.zeroone.star.project.dto.j3.purchase.PurchaseCheckDTO;
import com.zeroone.star.project.dto.j3.purchase.RevisePurchaseDTO;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.purchase.DO.BuyDO;
import com.zeroone.star.purchase.DO.BuyInfoDO;
import com.zeroone.star.purchase.mapper.AccountMapper;
import com.zeroone.star.purchase.mapper.BuyInfoMapper;
import com.zeroone.star.purchase.mapper.BuyMapper;
import com.zeroone.star.purchase.mapper.RoomMapper;
import com.zeroone.star.purchase.service.IBuyService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * <p>
 * 采购单 服务实现类
 * </p>
 *
 * @author 小夏
 * @since 2025-10-27
 */
@Service
@Transactional(rollbackFor = Exception.class)
@RequiredArgsConstructor
@Slf4j
public class BuyServiceImpl extends ServiceImpl<BuyMapper, BuyDO> implements IBuyService {

    @Autowired
    private  BuyMapper buyMapper;

    @Autowired
    private BuyInfoMapper buyInfoMapper;

    @Autowired
    private RoomMapper roomMapper;

    @Autowired
    private AccountMapper accountMapper;
    /**
     * @Description: 修改采购单
     * @Author: 正念
     */
    @Override
    public JsonVO<String> updateBuy(RevisePurchaseDTO revisePurchaseDTO) {
        //把前端接受的数据依次放到对应DO中去
        BuyDO buyDO = BuyDO.builder()
                .id(revisePurchaseDTO.getId())
                .supplier(revisePurchaseDTO.getSupplier())
                .time(revisePurchaseDTO.getTime())
                .number(revisePurchaseDTO.getNumber())
                .actual(revisePurchaseDTO.getActual())
                .money(revisePurchaseDTO.getMoney())
                .account(revisePurchaseDTO.getAccount())
                .people(revisePurchaseDTO.getPeople())
                .logistics(revisePurchaseDTO.getLogistics())
                .file(revisePurchaseDTO.getFile())
                .data(revisePurchaseDTO.getData())
                .examine(revisePurchaseDTO.getExamine())
                .checkStatus(revisePurchaseDTO.getCheckStatus())
                .build();
        //前端获取的
        int examineTemp = revisePurchaseDTO.getExamine();
        //数据库中的
        int examineSQL = buyMapper.selectById(revisePurchaseDTO.getId()).getExamine();
        int rows = buyMapper.updateByPurchaseId(buyDO);
        if( rows==0){
            return JsonVO.fail("更新失败,采购单记录不存在");
        }
        List<PurchaseBuyInfoDTO> details = revisePurchaseDTO.getDetails();
        //需要判断该条数据是否之前存在过，存在则修改，不存在就新增
        if(details!=null && !details.isEmpty()){
            for (PurchaseBuyInfoDTO detail : details) {
                String id = detail.getId();
                //折扣额
                BigDecimal dsc = detail.getPrice()
                        .multiply(detail.getDiscount())
                        .multiply(detail.getNums())
                        .multiply(BigDecimal.valueOf(0.01))
                        .setScale(4, RoundingMode.HALF_UP);
                //金额
                BigDecimal total = detail.getPrice()
                        .multiply(detail.getNums())
                        .subtract(dsc)
                        .setScale(4, RoundingMode.HALF_UP);
                //税额
                BigDecimal tat = total
                        .multiply(detail.getTax())
                        .multiply(BigDecimal.valueOf(0.01))
                        .setScale(4, RoundingMode.HALF_UP);
                //价税合计
                BigDecimal tpt = tat.add(total)
                        .setScale(4, RoundingMode.HALF_UP);
                BuyInfoDO buyInfoDO = BuyInfoDO.builder()
                        .id(detail.getId())
                        .pid(revisePurchaseDTO.getId())
                        .goods(detail.getGoods())
                        .unit(detail.getUnit())
                        .warehouse(detail.getWarehouse())
                        .price(detail.getPrice())
                        .nums(detail.getNums())
                        .discount(detail.getDiscount())
                        .dsc(dsc)
                        .total(total)
                        .tax(detail.getTax())
                        .tat(tat)
                        .tpt(tpt)
                        .data(detail.getData())
                        .retreat(detail.getRetreat())
                        .build();
                if(buyInfoMapper.selectById(buyInfoDO.getId()) == null){
                    rows = buyInfoMapper.insert(buyInfoDO);
                    if( rows==0){
                        return JsonVO.fail("更新失败,采购单详情插入失败");
                    }
                }
                else {
                    rows = buyInfoMapper.updateById(buyInfoDO);
                    if( rows==0){
                        return JsonVO.fail("更新失败,采购单详情更新失败");
                    }
                }
                //审核反审核相应的库存更新
                if(examineTemp!=examineSQL){
                    //需要去回档库存
                    if(examineTemp==0){
                        roomMapper.updateNumsByWarehouseAndGoods(detail.getWarehouse(), detail.getGoods(),detail.getNums());
                    } else if (examineTemp==1) {
                        //去消耗库存
                        roomMapper.updateNumsByWarehouseAndGoods(detail.getWarehouse(), detail.getGoods(),detail.getNums().multiply(BigDecimal.valueOf(-1)));

                    }
                    else{return JsonVO.fail("更新失败,审核数据不对");}
                }
            }
        }
         List<String> incomingIds = details.stream()
                .map(d -> StringUtils.hasText(d.getId()) ? d.getId() : null)
                .filter(Objects::nonNull).collect(Collectors.toList());
         buyInfoMapper.deleteByPidAndIdNotIn(revisePurchaseDTO.getId(), incomingIds);

        //审核反审核相应的资金更新
        if(examineTemp!=examineSQL){
            //需要去回档资金
            if(examineTemp==0){
                accountMapper.updateAccountByName(revisePurchaseDTO.getAccount(),revisePurchaseDTO.getMoney().multiply(BigDecimal.valueOf(-1)));
            } else if (examineTemp==1) {
                //去增加资金
                accountMapper.updateAccountByName(revisePurchaseDTO.getAccount(),revisePurchaseDTO.getMoney());
            }
            else{return JsonVO.fail("更新失败,审核数据不对");}
        }
        return JsonVO.success("更新成功");
    }

    /**
     * @Description: 核对/反核对（批量）
     * @Author: 正念
     */
    @Override
    public JsonVO<String> checkStatus(PurchaseCheckDTO checkList) {

        List<String> ids = checkList.getIds();
        int type = checkList.getType();
        for (String id : ids) {
            int row = buyMapper.updateCheckById(id,type);
            if(row==0){
                return JsonVO.fail("修改失败");
            }
        }
        return JsonVO.success("修改成功");
    }

    /**
     * @Description: 审核/反审核批量
     * @Author: 正念
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public JsonVO<String> examineStatus(PurchaseAuditDTO auditList) {
        List<String> ids = auditList.getIds();
        int target = auditList.getType(); // 0=反审核, 1=审核

        if (ids == null || ids.isEmpty()) {
            return JsonVO.fail("采购单ID列表不能为空");
        }

        int changed = 0;

        for (String id : ids) {
            try {
                BuyDO buyDO = buyMapper.selectById(id);
                if (buyDO == null) {
                    // 没找到采购单，继续下一个
                    log.warn("采购单不存在: {}", id);
                    continue;
                }

                int current = buyDO.getExamine();
                if (current == target) {
                    log.info("采购单 [{}] 状态相同，无需修改", id);
                    continue;
                }

                List<BuyInfoDO> infos = buyInfoMapper.selectByPid(id);
                if (infos == null || infos.isEmpty()) {
                    log.warn("采购单 [{}] 无明细", id);
                    continue;
                }

                // 库存更新逻辑
                for (BuyInfoDO info : infos) {
                    BigDecimal delta = info.getNums();
                    if (target == 0) {
                        roomMapper.updateNumsByWarehouseAndGoods(info.getWarehouse(), info.getGoods(), delta);
                    } else {
                        roomMapper.updateNumsByWarehouseAndGoods(info.getWarehouse(), info.getGoods(), delta.multiply(BigDecimal.valueOf(-1)));
                    }
                }

                // 资金更新逻辑
                if (target == 0) {
                    accountMapper.updateAccountByName(buyDO.getAccount(), buyDO.getMoney().multiply(BigDecimal.valueOf(-1)));
                } else {
                    accountMapper.updateAccountByName(buyDO.getAccount(), buyDO.getMoney());
                }

                changed++;

            } catch (Exception e) {
                // 捕获单条异常，打印日志，不影响其它条处理
                log.error("处理采购单 [{}] 失败: {}", id, e.getMessage(), e);
                return JsonVO.fail("处理采购单 " + id + " 时出错: " + e.getMessage());
            }
        }

        if (changed == 0) {
            return JsonVO.fail("没有任何采购单被修改，请检查ID是否正确或状态是否已一致");
        }

        return JsonVO.success("审核/反审核完成，共修改 " + changed + " 条");
    }

}
