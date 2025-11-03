package com.zeroone.star.purchase.service;

import javax.servlet.http.HttpServletResponse;

/**
 * 采购订单报表导出接口
 * @author: 加减法
 */
public interface IPurchaseOrderReportService {

    /**
     * 导出采购订单详细报表
     * @param response HttpServletResponse 对象，用于直接写入Excel流
     */
    void exportPurchaseOrderReport(HttpServletResponse response);
}
