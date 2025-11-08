package com.zeroone.star.report.controller;

import cn.hutool.core.date.DateTime;
import com.zeroone.star.project.components.easyexcel.EasyExcelComponent;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j8.report.wss_KazamataNeri.StockSummaryReportDTO;
import com.zeroone.star.project.j8.report.StockSummaryReportApis;
import com.zeroone.star.project.query.j8.report.StockSummaryReportQuery;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.report.service.StockSummaryReportService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.io.ByteArrayOutputStream;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/report/summary")
@Api(tags = "报表 - 商品收发汇总表")
public class StockSummaryReportController implements StockSummaryReportApis {

    @Autowired
    StockSummaryReportService stockSummaryReportService;

    @Resource
    EasyExcelComponent excel;

    /**
     * 查询商品收发汇总表
     *
     * @param stockSummaryReportQuery 条件查询
     * @return 查询结果
     */
    @PostMapping("/list")
    @ApiOperation("查询商品收发汇总表")
    public JsonVO<PageDTO<StockSummaryReportDTO>> listGoodsReceiptAndDispatchSummary(StockSummaryReportQuery stockSummaryReportQuery) {
        log.info("查询商品收发汇总表: {}, stockSummaryReportQuery");
        JsonVO<PageDTO<StockSummaryReportDTO>> result =  stockSummaryReportService.listGoodsReceiptAndDispatchSummary(stockSummaryReportQuery);
        return result;
    }

    @Override

    /**
     * 导出商品收发汇总表报表
     *
     * @param stockSummaryReportQuery 导出集合
     * @return 报表
     */
    @SneakyThrows
    @GetMapping(value = "/export", produces = "application/octet-stream")
    @ApiOperation("导出商品收发汇总表报表")
    public ResponseEntity<byte[]> exportWssExcel(StockSummaryReportQuery stockSummaryReportQuery) {
        List<StockSummaryReportDTO> exportData = stockSummaryReportService.exportWssExcel(stockSummaryReportQuery);

        //定义输出流
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

        // 生成Excel
        System.out.println("excel工具类是否为null：" + (excel == null));
        excel.export("商品收发汇总表", outputStream, StockSummaryReportDTO.class, exportData);

        // 响应给前端
        HttpHeaders headers = new HttpHeaders();
        String fileName = "wss-" + DateTime.now().toString("yyyyMMddHHmmssS") + ".xlsx";
        headers.setContentDispositionFormData("attachment", fileName);
        headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
        ResponseEntity<byte[]> res = new ResponseEntity<>(outputStream.toByteArray(), headers, HttpStatus.CREATED);
        outputStream.close();
        return res;
    }
}
