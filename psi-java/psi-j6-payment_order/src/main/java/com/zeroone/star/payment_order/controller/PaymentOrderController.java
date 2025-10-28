package com.zeroone.star.payment_order.controller;

import com.zeroone.star.payment_order.service.PaymentOrderExportService;
import com.zeroone.star.payment_order.service.PaymentOrderImportService;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;

@RestController
@RequestMapping("/payment-order")
public class PaymentOrderController {

    @Resource
    private PaymentOrderImportService importService;

    @PostMapping("/import")
    @ApiOperation("导入付款单数据（Excel）")
    public JsonVO<String> importPaymentOrder(@RequestParam("file") MultipartFile file) {
        return importService.importExcel(file);
    }

    @Resource
    private PaymentOrderExportService exportService;

    @GetMapping("/export/simple")
    @ApiOperation("导出付款单简单报表（Excel）")
    public void exportSimple(HttpServletResponse response) {
        exportService.exportSimpleExcel(response);
    }
    @GetMapping("/export/complex")
    @ApiOperation("导出付款单复杂报表（PDF）")
    public void exportComplex(HttpServletResponse response) {
        exportService.exportComplexPdf(response);
    }
}
