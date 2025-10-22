package com.zeroone.star.reportmanagement.controller.salesreport;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j5.salesreport.SalesRankingTableDTO;
import com.zeroone.star.project.dto.j5.salesreport.SalesReceiptDTO;
import com.zeroone.star.project.j5.salesreport.SalesReceiptApi;
import com.zeroone.star.project.query.j5.salesreport.SalesRankingTableQury;
import com.zeroone.star.project.query.j5.salesreport.SalesReceiptQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 销售收款表控制类
 * @author yu
 * @date 2025/10/21
 */
@RestController
@RequestMapping("/j5-reportmanagement/sales-receipt")
@Api(tags = "销售收款表")
public class SalesReceiptController implements SalesReceiptApi {

    @GetMapping()
    @ApiOperation(value = "销售收款表")
    @Override
    public JsonVO<PageDTO<SalesReceiptDTO>> listSalesReceipt(SalesReceiptQuery query) {
        return null;
    }

    @GetMapping(value = "/export",produces = "application/octet-stream")
    @ApiOperation(value = "导出销售收款表为Excel")
    @Override
    public ResponseEntity<byte[]> exportSalesReceiptToExcel(SalesReceiptQuery query) {
        return null;
    }


}
