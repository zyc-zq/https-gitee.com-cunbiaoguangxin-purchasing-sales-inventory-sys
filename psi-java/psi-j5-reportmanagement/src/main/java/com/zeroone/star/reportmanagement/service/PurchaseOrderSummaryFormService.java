package com.zeroone.star.reportmanagement.service;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j5.procurementreport.PurchaseOrderSummaryFormDTO;
import com.zeroone.star.project.query.j5.procurementreport.PurchaseOrderSummaryFormQuery;

import java.util.List;


/**
 * 采购订单汇总表服务接口
 */
public interface PurchaseOrderSummaryFormService {

    /**
     * 查询采购订单汇总列表
     *
     * @param query 查询参数
     * @return 汇总列表
     */
    PageDTO<PurchaseOrderSummaryFormDTO> listPurchaseSummary(PurchaseOrderSummaryFormQuery query);


}
