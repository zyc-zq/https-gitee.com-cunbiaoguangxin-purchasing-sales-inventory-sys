package com.zeroone.star.purchase.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.zeroone.star.project.dto.j3.purchase.PurchaseUpdateDTO;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.purchase.DO.BreDO;
import com.zeroone.star.purchase.DO.BreInfoDO;
import com.zeroone.star.purchase.mapper.BreInfoMapper;
import com.zeroone.star.purchase.service.IBreInfoService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.List;

/**
 * <p>
 * 采购退货单详情 服务实现类
 * </p>
 *
 * @author 小夏
 * @since 2025-10-27
 */
@Service
@RequiredArgsConstructor
public class BreInfoServiceImpl extends ServiceImpl<BreInfoMapper, BreInfoDO> implements IBreInfoService {
    private final BreServiceImpl breServiceImpl;

    /**
     * 更新采购退货单 实现
     *
     * @param purchaseUpdateDTO 要更新的参数列表
     * @return 状态码 1成功 0失败
     * @author 景旭
     */
    @Transactional
    public JsonVO<Integer> updateBreInfoDo(PurchaseUpdateDTO purchaseUpdateDTO) {
        String pid = purchaseUpdateDTO.getPid();
        BreInfoDO breInfoDO = new BreInfoDO();

        try {
            copy(purchaseUpdateDTO, breInfoDO);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        try {
            updateDO(purchaseUpdateDTO, breInfoDO, pid);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return JsonVO.success(1);
    }

    private void updateDO(PurchaseUpdateDTO purchaseUpdateDTO, BreInfoDO breInfoDO, String pid) {
        this.update(breInfoDO, new LambdaQueryWrapper<BreInfoDO>().eq(BreInfoDO::getPid, pid));
        breServiceImpl.updateBreDo(purchaseUpdateDTO);
    }

    private void copy(PurchaseUpdateDTO purchaseUpdateDTO, BreInfoDO breInfoDO) {
        breInfoDO.setGoods(purchaseUpdateDTO.getGoods());
        breInfoDO.setAttr(purchaseUpdateDTO.getAttr());
        breInfoDO.setUnit(purchaseUpdateDTO.getUnit());
        breInfoDO.setWarehouse(purchaseUpdateDTO.getWarehouse());
        breInfoDO.setBatch(purchaseUpdateDTO.getBatch());
        breInfoDO.setMfd(LocalDate.from(purchaseUpdateDTO.getMfd()));
        breInfoDO.setPrice(purchaseUpdateDTO.getPrice());
        breInfoDO.setNums(purchaseUpdateDTO.getNums());
        //前端没有这个字段，暂时填null
        breInfoDO.setSerial(null);
        BigDecimal dsc = purchaseUpdateDTO.getActual().subtract(purchaseUpdateDTO.getMoney());
        breInfoDO.setDsc(dsc);
        breInfoDO.setDiscount(dsc.divide(purchaseUpdateDTO.getActual(), 2, RoundingMode.HALF_UP));
        breInfoDO.setTotal(purchaseUpdateDTO.getTotal());
        breInfoDO.setData(purchaseUpdateDTO.getData());
    }

    @Transactional
    public JsonVO<Integer> deletePurchaseReturnForm(List<String> pids) {

        try {
            remove(pids);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return JsonVO.success(1);
    }

    private JsonVO<Integer> remove(List<String> pids) {
        if (!check(pids)) {
            return JsonVO.fail(0);
        }
        breServiceImpl.removeByIds(pids);
        this.remove(new LambdaQueryWrapper<BreInfoDO>()
                .in(BreInfoDO::getPid, pids));
        return JsonVO.success(1);
    }

    private boolean check(List<String> pids) {
        for (String pid : pids) {
            if(breServiceImpl.getById(pid).getExamine()==1){
                return true;
            }
        }
        return false;
    }

}
