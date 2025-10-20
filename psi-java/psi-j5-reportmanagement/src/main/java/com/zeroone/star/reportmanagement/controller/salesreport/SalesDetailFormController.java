package com.zeroone.star.reportmanagement.controller.salesreport;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j5.salesreport.SalesDetailFormDTO;
import com.zeroone.star.project.j5.salesreport.SalesDetailReportApi;
import com.zeroone.star.project.query.j5.salesreport.SalesDetailFormQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 销售明细表控制器
 * @author rainsilent
 * @date 2025/10/19
 */
@Api(tags = "销售明细表")
@RequestMapping("/j5-reportmanagement/sales-detail-form")
@RestController
public class SalesDetailFormController implements SalesDetailReportApi {
    @Override
    @ApiOperation(value = "查询销售明细表")
    @GetMapping("/query")
    public JsonVO<PageDTO<SalesDetailFormDTO>> listSalesDetailForm(SalesDetailFormQuery query) {
        return null;
    }

    @Override
    @ApiOperation(value = "导出销售明细表")
    @GetMapping("/export")
    public ResponseEntity<byte[]> exportSalesDetailFormToExcel(SalesDetailFormQuery query) {
        return null;
    }
}
