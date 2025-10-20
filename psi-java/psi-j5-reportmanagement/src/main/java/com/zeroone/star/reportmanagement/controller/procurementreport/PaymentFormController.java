package com.zeroone.star.reportmanagement.controller.procurementreport;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.j5.procurementreport.PaymentFormApi;
import com.zeroone.star.project.query.j5.procurementreport.ProcurementPaymentFormFormDTO;
import com.zeroone.star.project.query.j5.procurementreport.ProcurementPaymentFormQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 采购付款表单控制器
 */
@RestController
@RequestMapping("/j5-reportmanagement/procurement-payment-form")
@Api(tags = "采购付款表单")
public class PaymentFormController implements PaymentFormApi {


    @GetMapping
    @ApiOperation(value = "查询采购付款表单列表")
    @Override
    public JsonVO<PageDTO<ProcurementPaymentFormFormDTO>> listPaymentForm(ProcurementPaymentFormQuery query) {
        return null;
    }

    @GetMapping("/export")
    @ApiOperation(value = "导出采购付款表单到Excel")
    @Override
    public ResponseEntity<byte[]> exportPaymentFormToExcel(ProcurementPaymentFormQuery query) {
        return null;
    }
}
