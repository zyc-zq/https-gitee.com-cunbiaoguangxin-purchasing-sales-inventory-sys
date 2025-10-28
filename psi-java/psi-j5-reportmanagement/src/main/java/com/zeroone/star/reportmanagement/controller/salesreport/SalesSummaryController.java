package com.zeroone.star.reportmanagement.controller.salesreport;


import cn.hutool.core.date.DateTime;
import com.zeroone.star.project.components.easyexcel.EasyExcelComponent;
import com.zeroone.star.project.components.fastdfs.FastDfsClientComponent;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j5.salesreport.SalesSummaryDTO;
import com.zeroone.star.project.dto.j5.salesreport.SalesSummaryExportDTO;
import com.zeroone.star.project.query.j5.salesreport.SalesSummaryQuery;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.reportmanagement.entity.SalesSummaryDO;
import com.zeroone.star.reportmanagement.service.SalesSummaryService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

/*
* 销售报表 - 销售汇总
* @author taohu5564
* @date 2025/10/19
* */
@RestController
@RequestMapping("/j5-reportmanagement/sales-summary")
@Api(tags = "销售汇总表")
@Slf4j
public class SalesSummaryController {

    @Autowired
    private SalesSummaryService salesSummaryService;

    @Resource
    private EasyExcelComponent excel;

    @Resource
    private FastDfsClientComponent dfs;

    @GetMapping
    @ApiOperation("查询销售汇总表")
    public JsonVO<PageDTO<SalesSummaryDTO>> listSalesSummary(SalesSummaryQuery query) {
        log.info("开始销售汇总表的分页查询：{}",query);
        PageDTO<SalesSummaryDTO> pageDTO = salesSummaryService.query(query);
        return JsonVO.success(pageDTO);
    }

    @GetMapping(value = "/export",produces = "application/octet-stream")
    @ApiOperation("导出销售汇总表为Excel")
    public ResponseEntity<byte[]> exportSalesSummaryToExcel(SalesSummaryQuery query) throws Exception {
        // 1、查询数据(不使用分页查询)
        List<SalesSummaryExportDTO> data = salesSummaryService.queryForExport(query);

        // 定义输出流
        ByteArrayOutputStream out = new ByteArrayOutputStream();

        // 生成Excel
        excel.export("销售汇总报表",out,SalesSummaryExportDTO.class,data);

        // 上传到FastDFS服务器
        dfs.uploadFile(out.toByteArray(),"xlsx");

        // 响应给前端
        HttpHeaders headers = new HttpHeaders();
        String fileNanme = "rep-" + DateTime.now().toString("yyyyMMddHHmmss") + ".xlsx";
        headers.setContentDispositionFormData("attachment",fileNanme);
        headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
        ResponseEntity<byte[]> res = new ResponseEntity<>(out.toByteArray(), headers, HttpStatus.CREATED);
        return res;
    }
}
