package com.zeroone.star.project.j3.purchase;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j3.purchase.GeneratePurchaseDataDTO;
import com.zeroone.star.project.dto.j3.purchase.PurchaseOrderDetailDTO;
import com.zeroone.star.project.dto.j3.purchase.PurchaseOrderListDTO;
import com.zeroone.star.project.query.j3.purchase.PurchaseOrderQuery;
import com.zeroone.star.project.vo.JsonVO;

import java.util.List;

/**
 * @Author: 小夏
 * @CreateTime: 2025-10-18
 * @Description:采购订单相关接口定义
 * @Version: 1.0
 */
public interface PurchaseOrderApis {
    /**
     * 查询采购订单列表
     * @param query
     * @return
     */
    JsonVO<PageDTO<PurchaseOrderListDTO>> listPurchaseOrders(PurchaseOrderQuery query);

    /**
     * 获取指定订单详情
     * @param id
     * @return
     */
    JsonVO<PurchaseOrderDetailDTO> getDetailPurchaseOrder(String id);

    /**
     * 获取生成采购单数据
     * @param dto
     * @return
     */
    JsonVO<GeneratePurchaseDataDTO> generatePurchaseData(GeneratePurchaseDataDTO dto);

    /**
     * 批量审核采购订单
     * @param ids
     * @return
     */
    JsonVO<String> batchApprovePurchaseOrders(List<String> ids);

    /**
     * 批量反审核采购订单
     * @param ids
     * @return
     */
    JsonVO<String> batchUnauditPurchaseOrders(List<String> ids);
}
