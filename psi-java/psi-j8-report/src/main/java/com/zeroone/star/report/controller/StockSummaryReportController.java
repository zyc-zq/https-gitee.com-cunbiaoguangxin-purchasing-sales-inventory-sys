package com.zeroone.star.report.controller;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j8.report.wss_KazamataNeri.StockSummaryReportDTO;
import com.zeroone.star.project.j8.report.StockSummaryReportApis;
import com.zeroone.star.project.query.j8.report.StockSummaryReportQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/report/summary")
@Api(tags = "报表 - 商品收发汇总表")
public class StockSummaryReportController implements StockSummaryReportApis {

    /**
     * 查询商品收发汇总表
     *
     * @param stockSummaryReportQuery 条件查询
     * @return 查询结果
     */
    @GetMapping("/list")
    @ApiOperation("查询商品收发汇总表")
    public JsonVO<PageDTO<StockSummaryReportDTO>> listGoodsReceiptAndDispatchSummaryApis(StockSummaryReportQuery stockSummaryReportQuery) {
        return null;
    }

    /**
     * 导出商品收发汇总表报表
     *
     * @param stockSummaryReportQuery 导出集合
     * @return 报表
     */
    @GetMapping
    @ApiOperation("导出商品收发汇总表报表")
    public ResponseEntity<byte[]> exportWssExcel(StockSummaryReportQuery stockSummaryReportQuery) {
        return null;
    }
}
