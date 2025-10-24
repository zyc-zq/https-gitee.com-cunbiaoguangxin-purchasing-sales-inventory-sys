package com.zeroone.star.report.controller;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j8.report.wss_KazamataNeri.StockSummaryReportDTO;
import com.zeroone.star.project.j8.report.StockSummaryReportApis;
import com.zeroone.star.project.query.j8.report.StockSummaryReportQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiOperation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/wss")
@Api(tags = "报表-商品收发汇总表")
public class StockSummaryReportController implements StockSummaryReportApis {

    /**
     * 查询商品收发汇总表
     * @param stockSummaryReportQuery
     * @return
     */
    @Override
    @GetMapping("/list")
    @ApiOperation("查询商品收发汇总表")
    public JsonVO<PageDTO<StockSummaryReportDTO>> listGoodsReceiptAndDispatchSummaryApis(StockSummaryReportQuery stockSummaryReportQuery) {
        return null;
    }

    @Override
    @GetMapping
    @ApiOperation("导出商品收发汇总表报表")
    public ResponseEntity<byte[]> exportWssExcel(StockSummaryReportQuery stockSummaryReportQuery) {
        return null;
    }
}
