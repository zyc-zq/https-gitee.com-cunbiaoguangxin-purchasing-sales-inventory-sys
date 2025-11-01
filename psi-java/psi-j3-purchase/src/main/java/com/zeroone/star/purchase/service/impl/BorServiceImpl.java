package com.zeroone.star.purchase.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.zeroone.star.project.components.user.UserHolder;
import com.zeroone.star.project.dto.j3.purchase.PurchaseOrderAddDTO;
import com.zeroone.star.project.dto.j3.purchase.PurchaseOrderInfoDTO;
import com.zeroone.star.project.dto.j3.purchase.PurchaseOrderUpdateDTO;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.purchase.DO.BorDO;
import com.zeroone.star.purchase.DO.BorInfoDO;
import com.zeroone.star.purchase.mapper.BorMapper;
import com.zeroone.star.purchase.service.IBorInfoService;
import com.zeroone.star.purchase.service.IBorService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 采购订单 服务实现类
 * </p>
 *
 * @author 小夏
 * @since 2025-10-27
 */
@Service
public class BorServiceImpl extends ServiceImpl<BorMapper, BorDO> implements IBorService {

    @Resource
    private IBorInfoService borInfoService;
    @Resource
    private UserHolder userHolder;

    /**
     * 新增采购订单
     * @param purchaseOrderAddDTO
     * @return
     */
    @Transactional
    public JsonVO<String> addPurchaseOrder(PurchaseOrderAddDTO purchaseOrderAddDTO) {
        BorDO bor = BeanUtil.copyProperties(purchaseOrderAddDTO, BorDO.class);

        List<PurchaseOrderInfoDTO> borInfoDTOList = purchaseOrderAddDTO.getPurchaseOrderInfoDTOList();

        // 1、将bor插入数据库中，并返回生成的id
        bor.setExamine(0);      // 设置审核状态为未审核
        bor.setState(0);        // 设置入库状态为未入库
        try {
            bor.setUser(userHolder.getCurrentUser().getId());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        save(bor);

        String id = bor.getId();

        // 2、将borInfo插入到数据库中
        ArrayList<BorInfoDO> borInfoList = new ArrayList<>();
        for (PurchaseOrderInfoDTO borInfoDTO : borInfoDTOList) {
            BorInfoDO borInfo = BeanUtil.copyProperties(borInfoDTO, BorInfoDO.class);
            borInfo.setPid(id);    // 设置所属id
            borInfoList.add(borInfo);
        }
        borInfoService.saveBatch(borInfoList);

        return JsonVO.success(id);
    }

    /**
     * 修改采购订单
     * @param purchaseOrderUpdateDTO
     * @return
     */
    @Override
    @Transactional
    public JsonVO<String> updatePurchaseOrder(PurchaseOrderUpdateDTO purchaseOrderUpdateDTO) {

        String id = purchaseOrderUpdateDTO.getId();

        BorDO bor = BeanUtil.copyProperties(purchaseOrderUpdateDTO, BorDO.class);
        List<PurchaseOrderInfoDTO> borInfoDTOList = purchaseOrderUpdateDTO.getPurchaseOrderInfoDTOList();

        try {
            // 设置操作人 id
            bor.setUser(userHolder.getCurrentUser().getId());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        // 修改采购订单
        updateById(bor);

        // 修改采购订单详情
        // 1、删除原始的采购订单详情信息
        QueryWrapper<BorInfoDO> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("pid", id);
        borInfoService.remove(queryWrapper);
        // 2、插入新的采购订单详情信息
        ArrayList<BorInfoDO> borInfoList = new ArrayList<>();
        for (PurchaseOrderInfoDTO borInfoDTO : borInfoDTOList) {
            BorInfoDO borInfo = BeanUtil.copyProperties(borInfoDTO, BorInfoDO.class);
            borInfo.setPid(id);    // 设置所属id
            borInfoList.add(borInfo);
        }
        borInfoService.saveBatch(borInfoList);

        return JsonVO.success(id);
    }

    /**
     * 删除采购订单
     * @param ids
     * @return
     */
    @Transactional
    public JsonVO<String> deletePurchaseOrder(List<String> ids) {

        // 删除采购订单详情信息
        QueryWrapper<BorInfoDO> queryWrapper = new QueryWrapper<>();
        queryWrapper.in("pid", ids);
        borInfoService.remove(queryWrapper);

        // 删除采购订单
        removeByIds(ids);

        return JsonVO.success("删除采购订单成功！！");
    }


}
