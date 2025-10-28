package com.zeroone.star.payment_order.service.impl;

import com.zeroone.star.payment_order.service.PaymentOrderExportService;
import com.zeroone.star.project.components.easyexcel.EasyExcelComponent;
import com.zeroone.star.project.components.pdf.PdfComponent;
import com.zeroone.star.project.dto.j6.payment_order.PaymentOrderPdfDTO;
import com.zeroone.star.project.vo.j6.payment_order.PaymentOrderExportVO;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class PaymentOrderExportServiceImpl implements PaymentOrderExportService {

    @Resource
    private EasyExcelComponent easyExcelComponent;

    @Override
    public void exportSimpleExcel(HttpServletResponse response) {
        try {

            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.setCharacterEncoding("UTF-8");
            String fileName = URLEncoder.encode("付款单报表", "UTF-8").replaceAll("\\+", "%20");
            response.setHeader("Content-disposition", "attachment;filename*=UTF-8''" + fileName + ".xlsx");

            List<PaymentOrderExportVO> dataList = queryPaymentOrderData();

            easyExcelComponent.export(
                    "付款单列表",
                    response.getOutputStream(),
                    PaymentOrderExportVO.class,
                    dataList
            );
        } catch (IOException e) {
            throw new RuntimeException("导出失败：" + e.getMessage());
        }
    }


    private List<PaymentOrderExportVO> queryPaymentOrderData() {
        return null;
    }


    @Override
    public void exportComplexPdf(HttpServletResponse response) {
        try {
            // 1. 设置响应头
            response.setContentType("application/pdf");
            response.setCharacterEncoding("UTF-8");
            String fileName = URLEncoder.encode("付款单复杂报表", "UTF-8").replaceAll("\\+", "%20");
            response.setHeader("Content-disposition", "attachment;filename*=UTF-8''" + fileName + ".pdf");

            // 2. 准备报表数据（模拟）
            PaymentOrderPdfDTO pdfData = new PaymentOrderPdfDTO();
            pdfData.setTotalAmount(new BigDecimal("10000.00"));
            pdfData.setOrderList(queryPaymentOrderData()); // 复用之前的查询方法

            // 3. 转换数据为Map
            Map<String, Object> dataMap = new HashMap<>();
            dataMap.put("totalAmount", pdfData.getTotalAmount());
            dataMap.put("orderList", pdfData.getOrderList());

            // 4. 生成PDF并写入响应流
            PdfComponent pdfComponent = null;
            pdfComponent.generateToStream(
                    "payment_order_report.fo", // 模板文件名
                    dataMap,
                    new ByteArrayOutputStream() // 输出流（最终写入response）
            );
        } catch (Exception e) {
            throw new RuntimeException("PDF导出失败：" + e.getMessage());
        }
    }
}

