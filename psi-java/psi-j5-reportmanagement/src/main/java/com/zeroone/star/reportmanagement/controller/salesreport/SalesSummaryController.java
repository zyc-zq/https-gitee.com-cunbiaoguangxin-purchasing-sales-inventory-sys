package com.zeroone.star.reportmanagement.controller.salesreport;


import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j5.salessummary.SalesSummaryDTO;
import com.zeroone.star.project.j5.salesreport.SalesReportApi;
import com.zeroone.star.project.query.j5.salessummaryreport.SalesSummaryQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/*
* 销售报表 - 销售汇总
* @author taohu5564
* @date 2025/10/19
* */
@RestController
@RequestMapping("/j5-reportmanagement/sales-summary")
@Api(tags = "销售汇总表")
public class SalesSummaryController implements SalesReportApi {
    @GetMapping
    @ApiOperation("查询销售汇总表")
    @Override
    public JsonVO<PageDTO<SalesSummaryDTO>> listSalesSummary(SalesSummaryQuery query) {
        return null;
    }

    @GetMapping(value = "/export")
    @ApiOperation("导出销售汇总表为Excel")
    @Override
    public ResponseEntity<byte[]> exportSalesSummaryToExcel(SalesSummaryQuery query) {
        return null;
    }
}
