package com.zeroone.star.report.controller;

import cn.hutool.core.date.DateTime;
import com.zeroone.star.project.components.easyexcel.EasyExcelComponent;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j8.report.ProductStockDTO;
import com.zeroone.star.project.dto.j8.report.WarehouseDTO;
import com.zeroone.star.project.j8.report.StockBalanceReportApis;
import com.zeroone.star.project.query.j8.report.ProductStockBalanceQuery;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.report.service.IStockBalanceSummaryService;
import com.zeroone.star.report.service.impl.MsSampleMapper;
import io.swagger.annotations.Api;

import io.swagger.annotations.ApiOperation;

import lombok.SneakyThrows;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import java.io.ByteArrayOutputStream;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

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
    @Resource
    IStockBalanceSummaryService service;
    @Resource
    MsSampleMapper ms;
    @Resource
    EasyExcelComponent excel;
    private List<ProductStockDTO> productStockList;
    /**
     * @param queryDTO 包含查询条件的数据传输对象
     * @return 查询结果
     */
    @ApiOperation("查询库存余额")
    @GetMapping("select")
    public JsonVO<PageDTO<ProductStockDTO>> getProductStocksByCondition(ProductStockBalanceQuery queryDTO) {
      return   JsonVO.success(service.getProductStocksByCondition(queryDTO));
    }

    @ApiOperation("导出csv格式")
    @GetMapping("export/csv")
    public JsonVO<StockBalanceReportApis> exportProductStocksToCsv() {
        return null;
    }

    @ApiOperation("导出excel格式")
    @SneakyThrows
  //  @GetMapping("export/excel")
    @GetMapping(value = "export/excel", produces = "application/octet-stream")
    public ResponseEntity<byte[]> exportProductStocksToExcel() {
        // 定义输出流
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        // 生成Excel
        excel.export("库存余额报表", out, ProductStockDTO.class, productStockList);
        // 响应给前端
        HttpHeaders headers = new HttpHeaders();
        String filename = "rep-" + DateTime.now().toString("yyyyMMddHHmmssS") + ".xlsx";


        headers.setContentDispositionFormData("attachment", filename);
        headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
        ResponseEntity<byte[]> res = new ResponseEntity<>(out.toByteArray(), headers, HttpStatus.CREATED);
        out.close();
        return res;




        }
    @PostConstruct
    @ApiOperation("导出excel格式")
    public void initData() {
        productStockList = new ArrayList<>();
        // 模拟初始化10条ProductStockDTO数据
        for (int i = 1; i <= 10; i++) {
            ProductStockDTO stock = new ProductStockDTO();
            // stock.setId("PROD-" + i);
            stock.setProductName("商品名称" + i);
            stock.setProductCode("CODE-" + i);
            stock.setSpecification("规格" + i);
            stock.setUnit("个");
            stock.setTotalCost(new BigDecimal(i * 100));
            stock.setTotalQuantity(i * 10);
            stock.setOverallTotalCost(new BigDecimal(i * 1000));

            // 模拟仓库信息列表
            List<WarehouseDTO> warehouses = new ArrayList<>();
            WarehouseDTO warehouse = new WarehouseDTO();
            warehouse.setWarehouseName("仓库" + i);
            warehouses.add(warehouse);
            stock.setWarehouses(warehouses);

            productStockList.add(stock);
        }
    }












 /*   @Resource
    EasyExcelComponent excel;

    @SneakyThrows
    @GetMapping(value = "/export", produces = "application/octet-stream")
    @ApiOperation(value = "导出Excel")
    public ResponseEntity<byte[]> exportExcel() {
      return null;
    }*/
}
