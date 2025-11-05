package com.zeroone.star.report.controller;

import cn.hutool.core.date.DateTime;
import com.zeroone.star.project.components.easyexcel.EasyExcelComponent;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j8.report.ProductStockBalanceDTO;
import com.zeroone.star.project.dto.j8.report.ProductStockDTO;
import com.zeroone.star.project.j8.report.StockBalanceReportApis;
import com.zeroone.star.project.query.j8.report.ProductStockBalanceQuery;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.report.entity.StockBalanceSummary;
import com.zeroone.star.report.service.IProductStockBalanceViewService;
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

import javax.annotation.Resource;
import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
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
    IProductStockBalanceViewService service1;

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
    public JsonVO<PageDTO<ProductStockBalanceDTO>> getProductStocksByCondition(ProductStockBalanceQuery queryDTO) {
      return   JsonVO.success(service1.getProductStocksByCondition(queryDTO));
    }

   /* @ApiOperation("导出csv格式")
    @GetMapping("export/csv")
    public JsonVO<StockBalanceReportApis> exportProductStocksToCsv() {
*/
        @ApiOperation("导出csv格式")
        @GetMapping("/export/csv")
        public ResponseEntity<byte[]> exportProductStocksToCsv(ProductStockBalanceQuery queryDTO) {
            // 1. 获取数据（可复用Excel导出的数据查询逻辑，支持查询条件）




        // 1. 获取数据（可复用Excel导出的数据查询逻辑，支持查询条件）
        // 从数据库获取真实数据
       // List<ProductStockDTO> productStockList = service.getProductStocks();

            PageDTO<ProductStockBalanceDTO> pageDTO = service1.getProductStocksByCondition(queryDTO);
            List<ProductStockBalanceDTO> productStockList = pageDTO.getRows(); // 假设用getRecords()获取列表
           // List<ProductStockBalanceDTO> productStockList = service1.getProductStocksByCondition(queryDTO);
        // 2. 构建CSV内容
        StringBuilder csvContent = new StringBuilder();

        // 3. 添加CSV表头（根据实际DTO字段调整）
        csvContent.append("产品名称,编号,规格型号,单位,仓库名称,库存成本,库存数量,库存总成本,汇总成本,汇总数量,汇总总成本\n"); // 修改：移除末尾多余的逗号

        // 4. 添加数据行（处理特殊字符）
        for (ProductStockBalanceDTO dto : productStockList) {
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









    @ApiOperation("导出excel格式")
    @SneakyThrows
  //  @GetMapping("export/excel")
    @GetMapping(value = "export/excel", produces = "application/octet-stream")
    public ResponseEntity<byte[]> exportProductStocksToExcel(ProductStockBalanceQuery queryDTO) {

        // 从数据库获取真实数据
        // List<ProductStockDTO> productStockList = service.getProductStocks();

        PageDTO<ProductStockBalanceDTO> pageDTO = service1.getProductStocksByCondition(queryDTO);
        List<ProductStockBalanceDTO> productStockList = pageDTO.getRows();


        // 定义输出流
        ByteArrayOutputStream out = new ByteArrayOutputStream();


        // 生成Excel
        excel.export("库存余额报表", out, ProductStockBalanceDTO.class, productStockList);
        // 响应给前端
        HttpHeaders headers = new HttpHeaders();
        String filename = "rep-" + DateTime.now().toString("yyyyMMddHHmmssS") + ".xlsx";


        headers.setContentDispositionFormData("attachment", filename);
        headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
        ResponseEntity<byte[]> res = new ResponseEntity<>(out.toByteArray(), headers, HttpStatus.CREATED);
        out.close();
        return res;




        }














}
