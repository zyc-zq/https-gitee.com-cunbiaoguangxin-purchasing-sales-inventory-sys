package com.zeroone.star.report.controller;


import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j8.report.ProductStockDTO;
import com.zeroone.star.project.j8.report.StockBalanceReportApis;
import com.zeroone.star.project.query.j8.report.ProductStockBalanceQuery;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.report.service.IStockBalanceSummaryService;
import com.zeroone.star.report.service.impl.MsSampleMapper;
import io.swagger.annotations.ApiOperation;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * <p>
 * VIEW 前端控制器
 * </p>
 *
 * @author fy
 * @since 2025-10-26
 */
@RestController
@RequestMapping("/report/stock-balance-summary")
public class StockBalanceSummaryController implements StockBalanceReportApis {
    @Resource
    IStockBalanceSummaryService service;
    @Resource
    MsSampleMapper ms;

    @GetMapping("/query-one")
    @ApiOperation(value = "查询单个或多个数据")
    @Override
    public JsonVO<PageDTO<ProductStockDTO>> getProductStocksByCondition(@Validated  ProductStockBalanceQuery queryDTO) {
        //return JsonVO.success(service.getProductStocksByCondition(queryDTO));
        return JsonVO.success(service.getProductStocksByCondition(queryDTO));
    }

    @Override
    public JsonVO<StockBalanceReportApis> exportProductStocksToCsv() {
        return null;
    }

    @Override
    public ResponseEntity<byte[]> exportProductStocksToExcel() {
        return null;
    }
}

