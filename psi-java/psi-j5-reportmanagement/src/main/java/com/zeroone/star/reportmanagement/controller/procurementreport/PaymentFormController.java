package com.zeroone.star.reportmanagement.controller.procurementreport;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j5.procurementreport.PaymentFormFormDTO;
import com.zeroone.star.project.j5.procurementreport.PaymentFormApi;
import com.zeroone.star.project.query.j5.procurementreport.PaymentFormQuery;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.reportmanagement.service.PaymentFormService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 采购付款表单控制器
 */
@RestController
@RequestMapping("/j5-reportmanagement/procurement-payment-form")
@Api(tags = "采购付款表")
@RequiredArgsConstructor
public class PaymentFormController implements PaymentFormApi {
    private final PaymentFormService paymentFormService;

    @GetMapping
    @ApiOperation(value = "查询采购付款表单列表")
    @Override
    public JsonVO<PageDTO<PaymentFormFormDTO>> listPaymentForm(@Validated PaymentFormQuery query) {
        PageDTO<PaymentFormFormDTO> pageDTO = paymentFormService.listPaymentForm(query);
        return JsonVO.success(pageDTO);
    }

    @GetMapping("/export")
    @ApiOperation(value = "导出采购付款表单到Excel")
    @Override
    public ResponseEntity<byte[]> exportPaymentFormToExcel(PaymentFormQuery query) {
        return null;
    }
}
