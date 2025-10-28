package com.zeroone.star.payment_order.controller;

import cn.hutool.core.date.DateTime;
import com.alibaba.excel.EasyExcel;
import com.zeroone.star.payment_order.listener.OmyImportListener;
import com.zeroone.star.payment_order.service.IOmyService;
import com.zeroone.star.project.components.easyexcel.EasyExcelComponent;
import com.zeroone.star.project.dto.j6.payment_order.OmyImportDTO;
import com.zeroone.star.project.vo.j6.payment_order.OmyInfoDetailVO;
import com.zeroone.star.project.vo.j6.payment_order.OmySimpleVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.SneakyThrows;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.List;

/**
 * 付款单控制器（处理导入导出及其他业务接口）
 */
@RestController
@RequestMapping("/payment")
@Api(tags = "付款单管理接口")
public class PaymentController {

    @Resource
    private IOmyService omyService;

    @Resource
    private EasyExcelComponent excelComponent;

    /**
     * 批量导入付款单（Excel导入）
     */
    @PostMapping("/import")
    @ApiOperation(value = "批量导入付款单")
    public String batchImport(@RequestParam("file") MultipartFile file) throws Exception {
        try (InputStream inputStream = file.getInputStream()) {
            // 1. 创建监听器（用于收集数据）
            OmyImportListener listener = new OmyImportListener();

            // 2. 使用EasyExcel原生API读取Excel，传入监听器
            EasyExcel.read(inputStream, OmyImportDTO.class, listener).sheet().doRead();

            // 3. 从监听器中获取读取到的数据列表
            List<OmyImportDTO> importList = listener.getDataList();

            // 4. 调用Service批量导入
            int successCount = omyService.batchImport(importList);
            return "导入成功，共导入" + successCount + "条数据";
        }
    }

    /**
     * 导出简单报表（付款单主表）
     */
    @SneakyThrows
    @GetMapping(value = "/export/simple", produces = "application/octet-stream")
    @ApiOperation(value = "导出付款单简单报表")
    public ResponseEntity<byte[]> exportSimpleReport() {
        // 1. 查询数据
        List<OmySimpleVO> dataList = omyService.listAllForSimpleReport();

        // 2. 生成Excel
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        excelComponent.export("付款单简单报表", out, OmySimpleVO.class, dataList);

        // 3. 响应给前端
        HttpHeaders headers = new HttpHeaders();
        String filename = "payment-simple-" + DateTime.now().toString("yyyyMMddHHmmssS") + ".xlsx";
        headers.setContentDispositionFormData("attachment", filename);
        headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);

        ResponseEntity<byte[]> response = new ResponseEntity<>(out.toByteArray(), headers, HttpStatus.CREATED);
        out.close();
        return response;
    }

    /**
     * 导出详细报表（付款单详情表）
     */
    @SneakyThrows
    @GetMapping(value = "/export/detail", produces = "application/octet-stream")
    @ApiOperation(value = "导出付款单详细报表")
    public ResponseEntity<byte[]> exportDetailReport() {
        // 1. 查询数据
        List<OmyInfoDetailVO> dataList = omyService.listAllForDetailReport();

        // 2. 生成Excel
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        excelComponent.export("付款单详细报表", out, OmyInfoDetailVO.class, dataList);

        // 3. 响应给前端
        HttpHeaders headers = new HttpHeaders();
        String filename = "payment-detail-" + DateTime.now().toString("yyyyMMddHHmmssS") + ".xlsx";
        headers.setContentDispositionFormData("attachment", filename);
        headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);

        ResponseEntity<byte[]> response = new ResponseEntity<>(out.toByteArray(), headers, HttpStatus.CREATED);
        out.close();
        return response;
    }
}