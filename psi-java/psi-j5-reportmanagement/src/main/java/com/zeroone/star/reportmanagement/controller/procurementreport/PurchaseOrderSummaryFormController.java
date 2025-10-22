package com.zeroone.star.reportmanagement.controller.procurementreport;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j5.procurementreport.PurchaseOrderSummaryFormDTO;
import com.zeroone.star.project.dto.j5.procurementreport.PurchaseOrderTrackingFormDTO;
import com.zeroone.star.project.j5.procurementreport.PurchaseOrderSummaryFormApi;
import com.zeroone.star.project.query.j5.procurementreport.PurchaseOrderSummaryFormQuery;
import com.zeroone.star.project.query.j5.procurementreport.PurchaseOrderTrackingFormQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 采购订单汇总表控制器类
 * @author yu
 * @date 2025/10/18
 */
@RestController
@RequestMapping("/j5-reportmanagement/purchase-order-summary-form")
@Api(tags = "采购订单汇总表")
public class PurchaseOrderSummaryFormController implements PurchaseOrderSummaryFormApi {

    @GetMapping()
    @ApiOperation(value = "查询采购订单汇总表")
    @Override
    public JsonVO<PageDTO<PurchaseOrderSummaryFormDTO>> listPurchaseOrderSummaryForm(PurchaseOrderSummaryFormQuery query) {
        return null;
    }

    @GetMapping(value = "/export", produces = "application/octet-stream")
    @ApiOperation(value = "导出采购订单汇总表为Excel")
    @Override
    public ResponseEntity<byte[]> exportPurchaseOrderSummaryFormToExcel(PurchaseOrderSummaryFormQuery query) {
        return null;
    }
}
