package com.zeroone.star.purchase.service;

import com.zeroone.star.project.dto.j3.purchase.PurchaseOrderAddDTO;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.purchase.DO.BorDO;
import com.baomidou.mybatisplus.extension.service.IService;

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
     * @author 小可
     * @return
     */
    JsonVO<String> addPurchaseOrder(PurchaseOrderAddDTO purchaseOrderAddDTO);
}
