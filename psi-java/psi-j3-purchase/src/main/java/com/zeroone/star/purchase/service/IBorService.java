package com.zeroone.star.purchase.service;

import com.zeroone.star.project.dto.j3.purchase.PurchaseOrderAddDTO;
import com.zeroone.star.project.dto.j3.purchase.PurchaseOrderUpdateDTO;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.purchase.DO.BorDO;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * <p>
 * 采购订单 服务类
 * </p>
 *
 * @author 小夏
 * @since 2025-10-27
 */
public interface IBorService extends IService<BorDO> {

    /**
     * 新增采购订单
     * @param purchaseOrderAddDTO
     * @return
     */
    JsonVO<String> addPurchaseOrder(PurchaseOrderAddDTO purchaseOrderAddDTO);

    /**
     * 修改采购订单
     * @param purchaseOrderUpdateDTO
     * @return
     */
    JsonVO<String> updatePurchaseOrder(PurchaseOrderUpdateDTO purchaseOrderUpdateDTO);

    /**
     * 删除采购订单
     * @param ids
     * @return
     */
    JsonVO<String> deletePurchaseOrder(List<String> ids);
}
