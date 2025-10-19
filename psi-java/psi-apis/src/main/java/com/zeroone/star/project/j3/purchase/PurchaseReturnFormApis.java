package com.zeroone.star.project.j3.purchase;

import com.zeroone.star.project.vo.JsonVO;

/**
 * @Author: 小夏
 * @CreateTime: 2025-10-18
 * @Description: 采购退货单相关接口
 * @Version: 1.0
 */
public interface PurchaseReturnFormApis {
    public JsonVO deletePurchaseReturnForm();

    public JsonVO updatePurchaseReyurnForm();

    public JsonVO checkOut();

}
