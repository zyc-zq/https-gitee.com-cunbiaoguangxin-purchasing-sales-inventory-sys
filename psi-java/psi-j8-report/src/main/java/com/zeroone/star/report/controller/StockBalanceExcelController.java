package com.zeroone.star.report.controller;

import cn.hutool.core.date.DateTime;
import com.zeroone.star.project.components.easyexcel.EasyExcelComponent;
import com.zeroone.star.project.dto.j8.report.ProductStockDTO;
import com.zeroone.star.project.dto.j8.report.WarehouseDTO;
//import com.zeroone.star.sample.test.entity.User;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.SneakyThrows;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import java.io.ByteArrayOutputStream;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 描述：Excel操作示例接口  //主要是测试用的
 * </p>
 * <p>版权：&copy;01星球</p>
 * <p>地址：01星球总部</p>
 * @author fy
 * @version 1.0.0
 */
@Controller
@RequestMapping("/excel")
@Api(tags = "商品库存余额表Excel操作示例接口 测试测试测试测试测试测试测试测试测试")
public class StockBalanceExcelController {
   // private List<User> users;
    private List<ProductStockDTO> productStockList;
    @PostConstruct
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

    @Resource
    EasyExcelComponent excel;

    @SneakyThrows
    @GetMapping(value = "/export", produces = "application/octet-stream")
    @ApiOperation(value = "导出Excel")
    public ResponseEntity<byte[]> exportExcel() {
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












/*

    // 注入实际数据访问接口（根据项目实际的Mapper接口名调整）
    @Resource
    private ProductStockMapper productStockMapper;
    @Resource
    private WarehouseMapper warehouseMapper;

    // 实际数据不需要初始化模拟数据，移除@PostConstruct的initData方法


    @Resource
    EasyExcelComponent excel;

    @SneakyThrows
    @GetMapping(value = "/export", produces = "application/octet-stream")
    @ApiOperation(value = "导出Excel（实际数据）")
    public ResponseEntity<byte[]> exportExcel() {
        // 1. 从数据库查询实际商品库存数据（替换模拟数据）
        // 注意：这里的查询方法需根据实际Mapper接口实现调整，例如查询所有库存数据
        List<ProductStockDTO> productStockList = productStockMapper.selectAllProductStock();

        // 2. 为每个商品补充实际仓库数据（根据业务逻辑关联查询）
        for (ProductStockDTO stock : productStockList) {
            // 假设通过商品ID查询该商品在各仓库的库存明细
            String productId = stock.getProductStocksByCondition(); // 假设DTO有商品ID字段
            List<WarehouseDTO> warehouses = warehouseMapper.getProductStocksByCondition(ProductStockBalanceQuery queryDTO);//selectByProductId(productId);
            stock.setWarehouses(warehouses); // 设置实际仓库数据
        }

        // 3. 生成并导出Excel（保持原有逻辑）
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        excel.export("库存余额报表", out, ProductStockDTO.class, productStockList);

        HttpHeaders headers = new HttpHeaders();
        String filename = "rep-" + DateTime.now().toString("yyyyMMddHHmmssS") + ".xlsx";
        headers.setContentDispositionFormData("attachment", filename);
        headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
        ResponseEntity<byte[]> res = new ResponseEntity<>(out.toByteArray(), headers, HttpStatus.CREATED);
        out.close();
        return res;
    }

*/



































}
