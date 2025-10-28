package com.zeroone.star.payment_order.service;

import javax.servlet.http.HttpServletResponse;

public interface PaymentOrderExportService {
    // 导出简单报表
    void exportSimpleExcel(HttpServletResponse response);
    void exportComplexPdf(HttpServletResponse response);
}
