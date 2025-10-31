package com.zeroone.star.report.controller;

import cn.hutool.core.date.DateTime;
import com.zeroone.star.project.components.easyexcel.EasyExcelComponent;
import com.zeroone.star.project.dto.j8.report.ProductStockDTO;
//import com.zeroone.star.sample.test.entity.User;
import com.zeroone.star.project.query.j8.report.ProductStockBalanceQuery;
import com.zeroone.star.report.service.IStockBalanceSummaryService;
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

import javax.annotation.Resource;
import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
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
    @Resource
    IStockBalanceSummaryService service;

    @ApiOperation("导出csv格式")
    @GetMapping("/export/csv")
    public ResponseEntity<byte[]> exportProductStocksToCsv(ProductStockBalanceQuery queryDTO) throws UnsupportedEncodingException {
        // 1. 获取数据（可复用Excel导出的数据查询逻辑，支持查询条件）
        // 从数据库获取真实数据
        List<ProductStockDTO> productStockList = service.getProductStocks();

        // 2. 构建CSV内容
        StringBuilder csvContent = new StringBuilder();

        // 3. 添加CSV表头（根据实际DTO字段调整）
        csvContent.append("产品名称,编号,规格型号,单位,仓库名称,库存成本,库存数量,库存总成本,汇总成本,汇总数量,汇总总成本\n"); // 修改：移除末尾多余的逗号

        // 4. 添加数据行（处理特殊字符）
        for (ProductStockDTO dto : productStockList) {
            csvContent.append(escapeCsvField(dto.getProductName())).append(",")
                    .append(escapeCsvField(dto.getProductCode())).append(",")
                    .append(escapeCsvField(dto.getSpecification())).append(",")
                    .append(escapeCsvField(dto.getUnit())).append(",")
                    .append(escapeCsvField(dto.getWarehouses())).append(",")
                    .append(escapeCsvField(dto.getCost())).append(",")
                    .append(escapeCsvField(String.valueOf(dto.getQuantity()))).append(",")
                    .append(escapeCsvField(String.valueOf(dto.getTalCost()))).append(",")
                    .append(escapeCsvField(dto.getTalCost())).append(",")
                    .append(escapeCsvField(dto.getTotalCost())).append(",")
                    .append(escapeCsvField(dto.getTotalQuantity())).append(",")
                    .append(escapeCsvField(dto.getOverallTotalCost())).append("\n"); // 修改：将末尾逗号改为换行符
        }

        // 5. 设置响应头 - 【主要修改部分】
        HttpHeaders headers = new HttpHeaders();
        // 修改：移除文件下载相关的响应头设置
        // 修改：设置内容类型为文本，而不是文件下载
        headers.setContentType(MediaType.parseMediaType("text/plain; charset=UTF-8"));

        // 修改：移除以下文件下载相关的代码
        // String fileName = URLEncoder.encode("库存余额报表.csv", "UTF-8");
        // headers.setContentDispositionFormData("attachment", fileName);
        // headers.setContentType(MediaType.parseMediaType("text/csv; charset=UTF-8"));

        // 6. 返回CSV数据
        return new ResponseEntity<>(csvContent.toString().getBytes(StandardCharsets.UTF_8), headers, HttpStatus.OK);
    }

    /**
     * 处理CSV特殊字符（包含逗号、引号、换行符时需要用双引号包裹）
     */
    private String escapeCsvField(String field) {
        if (field == null) {
            return "";
        }
        // 如果包含逗号、双引号、换行符，需要用双引号包裹
        if (field.contains(",") || field.contains("\"") || field.contains("\n") || field.contains("\r")) {
            // 双引号需要转义为两个双引号
            return "\"" + field.replace("\"", "\"\"") + "\"";
        }
        return field;
    }

    // 处理非字符串类型的字段转换
    private String escapeCsvField(Object field) {
        return escapeCsvField(field != null ? field.toString() : "");
    }
















    /*

    @ApiOperation("导出csv格式")
    @GetMapping("/export/csv")
    public ResponseEntity<byte[]> exportProductStocksToCsv(ProductStockBalanceQuery queryDTO) throws UnsupportedEncodingException, UnsupportedEncodingException {
        // 1. 获取数据（可复用Excel导出的数据查询逻辑，支持查询条件）
        // 从数据库获取真实数据
        List<ProductStockDTO> productStockList = service.getProductStocks();

        // 2. 构建CSV内容
        StringBuilder csvContent = new StringBuilder();

        // 3. 添加CSV表头（根据实际DTO字段调整）
        csvContent.append("产品ID,产品名称,库存数量,库存金额,仓库名称,\n");

        // 4. 添加数据行（处理特殊字符）
        for (ProductStockDTO dto : productStockList) {
            csvContent.append(escapeCsvField(dto.getId())).append(",")
                    .append(escapeCsvField(dto.getProductName())).append(",")
                    .append(escapeCsvField(String.valueOf(dto.getQuantity()))).append(",")
                    .append(escapeCsvField(String.valueOf(dto.getTalCost()))).append(",")
                    .append(escapeCsvField(dto.getWarehouses())).append(",");
                   // .append(escapeCsvField(dto.getRecordDate())).append("\n");
        }

        // 5. 设置响应头
        HttpHeaders headers = new HttpHeaders();
        // 处理中文文件名
        String fileName = URLEncoder.encode("库存余额报表.csv", "UTF-8");
        headers.setContentDispositionFormData("attachment", fileName);
        headers.setContentType(MediaType.parseMediaType("text/csv; charset=UTF-8"));

        // 6. 返回CSV数据
        return new ResponseEntity<>(csvContent.toString().getBytes(StandardCharsets.UTF_8), headers, HttpStatus.OK);
    }



    private String escapeCsvField(String field) {
        if (field == null) {
            return "";
        }
        // 如果包含逗号、双引号、换行符，需要用双引号包裹
        if (field.contains(",") || field.contains("\"") || field.contains("\n") || field.contains("\r")) {
            // 双引号需要转义为两个双引号
            return "\"" + field.replace("\"", "\"\"") + "\"";
        }
        return field;
    }

    // 处理非字符串类型的字段转换
    private String escapeCsvField(Object field) {
        return escapeCsvField(field != null ? field.toString() : "");
    }
*/















































  /* @Resource
   IStockBalanceSummaryService service;
    @Resource
    EasyExcelComponent excel;

    @SneakyThrows
    @GetMapping(value = "/export", produces = "application/octet-stream")
    @ApiOperation(value = "导出Excel")
    public ResponseEntity<byte[]> exportExcel() {

        // 从数据库获取真实数据
        List<ProductStockDTO> productStockList = service.getProductStocks();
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
        return res;*/


}







































