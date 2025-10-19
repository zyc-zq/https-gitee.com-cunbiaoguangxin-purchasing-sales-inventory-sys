package com.zeroone.star.project.j3.purchase;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j3.purchase.PurchaseReturnAddDTO;
import com.zeroone.star.project.dto.j3.purchase.PurchaseReturnDetailDTO;
import com.zeroone.star.project.dto.j3.purchase.PurchaseReturnListDTO;
import com.zeroone.star.project.query.j3.purchase.PurchaseReturnQuery;
import com.zeroone.star.project.vo.JsonVO;

import java.util.List;

/**
 * @Author: 小夏
 * @CreateTime: 2025-10-18
 * @Description: 采购退货单相关接口
 * @Version: 1.0
 */
public interface PurchaseReturnFormApis {

    /**
     * @Author: xiaoliu
     * @CreateTime: 2025-10-20
     * 获取采购退货单列表（条件+分页）
     * @param purchaseReturnQuery
     * @return 采购退货单列表
     */
    JsonVO<PageDTO<PurchaseReturnListDTO>> listPurchaseReturns(PurchaseReturnQuery purchaseReturnQuery);

    /**
     * @Author: xiaoliu
     * @CreateTime: 2025-10-20
     * 获取采购退货单详情
     * @param id 采购退货单id
     * @return 采购退货单详情
     */
    JsonVO<List<PurchaseReturnDetailDTO>> getPurchaseReturnDetail(String id);

    /**
     * @Author: xiaoliu
     * @CreateTime: 2025-10-20
     * 新增采购退货单
     * @param purchaseReturnAddDTO 采购退货单详情
     * @return 采购退货单id
     */
    JsonVO<Long> savePurchaseReturn(PurchaseReturnAddDTO purchaseReturnAddDTO);

}
