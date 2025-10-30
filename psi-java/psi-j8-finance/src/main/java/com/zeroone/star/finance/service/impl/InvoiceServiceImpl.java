package com.zeroone.star.finance.service.impl;

import cn.hutool.core.date.DateTime;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.zeroone.star.finance.entity.Invoice;
import com.zeroone.star.finance.entity.InvoiceExportDTO;
import com.zeroone.star.finance.mapper.InvoiceMapper;
import com.zeroone.star.finance.service.IInvoiceService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zeroone.star.project.components.easyexcel.EasyExcelComponent;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 发票详情 服务实现类
 * </p>
 *
 * @author 幻風
 * @since 2025-10-24
 */
@Service
public class InvoiceServiceImpl extends ServiceImpl<InvoiceMapper, Invoice> implements IInvoiceService {

    @Resource
    private EasyExcelComponent excel;

    @Resource
    private InvoiceMapper invoiceMapper;

    // 日期格式化器
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyyMMddHHmmssS");


    /**
     * 导出购销发票的数据为excel
     * @return ResponseEntity<Object> 下载的地址
     * @throws IOException
     */
    @Override
    public ResponseEntity<Object> exportInvoiceExcel() throws IOException {
        // 1. 查询导出数据
        List<InvoiceExportDTO> exportData = invoiceMapper.getInvoiceExportData();
        // 2. 处理空数据
        if (CollectionUtils.isEmpty(exportData)) {
            exportData = new ArrayList<>();
        }
        // 3. 生成Excel
        try (ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            // EasyExcel导出
            excel.export("购销发票明细", out, InvoiceExportDTO.class, exportData);

            // 4. 构建响应头
            HttpHeaders headers = new HttpHeaders();
            String fileName = "购销发票数据报表" + LocalDateTime.now().format(DATE_FORMATTER) + ".xlsx";
            headers.setContentDispositionFormData("attachment", fileName);
            // 指定Excel专用媒体类型
            headers.setContentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"));
            ResponseEntity<Object> response = new ResponseEntity<>(out.toByteArray(), headers, HttpStatus.OK);
            //System.err.println(response);
            return response;
        }
    }


    /**
     *导出发票的数据为cvs
     * @return ResponseEntity<Object>
     */
    @Override
        public ResponseEntity<Object> exportInvoiceCsv() {

        // 1. 查询导出数据
        List<InvoiceExportDTO> exportData = invoiceMapper.getInvoiceExportData();

        // 2. 处理空数据
        if (CollectionUtils.isEmpty(exportData)) {
            exportData = new ArrayList<>();
        }

        // 3. 生成 CSV 格式内容
        StringBuilder csvBuilder = new StringBuilder();

        // 写入表头
        csvBuilder.append("单据类型,所属组织,往来单位,单据时间,单据编号,发票状态,单据金额（元）,已开票金额（元）,未开票金额（元）\n");

        // 日期格式化工具
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        // 写入数据行
        for (InvoiceExportDTO dto : exportData) {
            csvBuilder
                    .append(dto.getBillType() == null ? "" : dto.getBillType()).append(",")
                    .append(dto.getOrg() == null ? "" : dto.getOrg()).append(",")
                    .append(dto.getContactUnit() == null ? "" : dto.getContactUnit()).append(",")
                    .append(dto.getBillTime() != null ? dto.getBillTime().format(timeFormatter) : "").append(",")
                    .append(dto.getBillNumber() == null ? "" : dto.getBillNumber()).append(",")
                    .append(dto.getInvoiceStatus() == null ? "" : dto.getInvoiceStatus()).append(",")
                    .append(dto.getBillAmount() == null ? "" : dto.getBillAmount()).append(",")
                    .append(dto.getInvoicedAmount() == null ? "" : dto.getInvoicedAmount()).append(",")
                    .append(dto.getUninvoicedAmount() == null ? "" : dto.getUninvoicedAmount())
                    .append("\n");
        }

        // 4. 构建响应头
        HttpHeaders headers = new HttpHeaders();
        String fileName = "发票明细报表_" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss")) + ".csv";
        headers.setContentDispositionFormData("attachment", fileName);
        // 明确CSV格式与UTF-8编码
        headers.setContentType(MediaType.parseMediaType("text/csv; charset=UTF-8"));

        // 5. 返回响应
        byte[] csvBytes = csvBuilder.toString().getBytes(StandardCharsets.UTF_8);
        return new ResponseEntity<>(csvBytes, headers, HttpStatus.OK);

    }
}
