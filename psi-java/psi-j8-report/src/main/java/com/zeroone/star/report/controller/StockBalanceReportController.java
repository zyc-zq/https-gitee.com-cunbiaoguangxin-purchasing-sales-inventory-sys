package com.zeroone.star.report.controller;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j8.report.ProductStockDTO;
import com.zeroone.star.project.j8.report.StockBalanceReportApis;
import com.zeroone.star.project.query.j8.report.ProductStockBalanceQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;

import io.swagger.annotations.ApiOperation;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * 库存余额 控制器类
 *
 * @param
 * @return 产品库存分页数据传输对象
 * autor:冯烨
 */
@RestController
@RequestMapping("/report/balance")
@Api(tags = "报表 - 库存余额管理")
public class StockBalanceReportController implements StockBalanceReportApis {

    /**
     * @param queryDTO 包含查询条件的数据传输对象
     * @return 查询结果
     */
    @ApiOperation("查询库存余额")
    @GetMapping("select")
    public JsonVO<PageDTO<ProductStockDTO>> getProductStocksByCondition(@RequestBody ProductStockBalanceQuery queryDTO) {
        return null;
    }

    @ApiOperation("导出csv格式")
    @GetMapping("export/csv")
    public JsonVO<StockBalanceReportApis> exportProductStocksToCsv() {
        return null;
    }

    @ApiOperation("导出excel格式")
    @GetMapping("export/excel")
    public ResponseEntity<byte[]> exportProductStocksToExcel() {
        return null;
    }
}
