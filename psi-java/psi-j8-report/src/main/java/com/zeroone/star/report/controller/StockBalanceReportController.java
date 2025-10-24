package com.zeroone.star.report.controller;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j8.report.ProductStockDTO;
import com.zeroone.star.project.j8.report.StockBalanceReportApis;
import com.zeroone.star.project.query.j8.report.ProductStockBalanceQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;

import io.swagger.annotations.ApiOperation;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

/**
 * 库存余额 控制器类
 * @param
 * @return 产品库存分页数据传输对象
 * autor:冯烨
 */
@RestController
@RequestMapping("/stock")
@Api(tags = "库存余额管理")
public class StockBalanceReportController implements StockBalanceReportApis {
    @Override
    @ApiOperation("获取全部")
    @GetMapping("/all")
    public JsonVO<PageDTO<ProductStockDTO>> getAllProductStocks() {
        return null;
    }

    @Override
    @ApiOperation("查询库存余额")
    @GetMapping("select")
    public JsonVO<PageDTO<ProductStockDTO>> getProductStocksByCondition(@RequestBody ProductStockBalanceQuery queryDTO) {
        return null;
    }


    @Override
    @ApiOperation("导出excel格式")
    @GetMapping("export/excel")
    public JsonVO<StockBalanceReportApis> exportProductStocksToCsv(MultipartFile file) {
        return null;
    }

   /* @Override
    @ApiOperation("导出excel格式")
    @GetMapping("export/excel")
    public ResponseEntity<byte[]> exportProductStocksToExcel() {
        return null;
    }*/





/*

    @Override
    @ApiOperation("修改")
    @PutMapping("updata")
    public JsonVO<Boolean> updateProductStock(@RequestBody ProductStockDTO productStockDTO) {
        return null;
    }
*/

  /*  @Override
    @ApiOperation("删除")
    @DeleteMapping ("delete")
    public JsonVO<Boolean> deleteProductStock(@PathVariable Long id) {
        return null;
    }*/
    /*@Override
    @ApiOperation("导出csv格式")
    @GetMapping("/export/csv")
    public ResponseEntity<byte[]> exportProductStocksToCsv() {
        return null;
    }*/
}
