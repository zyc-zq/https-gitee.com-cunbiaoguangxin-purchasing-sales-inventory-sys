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
        // 3. 生成CSV格式内容
        StringBuilder csvBuilder = new StringBuilder();
        // 写入表头
        csvBuilder.append("单据ID,单据类型,所属单据ID,开票时间,发票号码,发票抬头,开票金额,发票附件路径,备注信息,所属组织,采购单号,采购总金额,供应商名称\n");
        // 日期格式化工具
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        // 写入数据行
        for (InvoiceExportDTO dto : exportData) {
            csvBuilder.append(dto.getId()).append(",")
                    .append(dto.getType()).append(",")
                    .append(dto.getClazz()).append(",")
                    .append(dto.getTime() != null ? dto.getTime().format(timeFormatter) : "").append(",")
                    .append(dto.getNumber()).append(",")
                    .append(dto.getTitle()).append(",")
                    .append(dto.getMoney() != null ? dto.getMoney().toString() : "").append(",")
                    .append(dto.getFile() == null ? "" : dto.getFile()).append(",")
                    .append(dto.getData() == null ? "" : dto.getData()).append(",")
                    .append(dto.getFrame() == null ? "" : dto.getFrame()).append(",")
                    .append(dto.getInfoNumber() == null ? "" : dto.getInfoNumber()).append(",")
                    .append(dto.getTotal() != null ? dto.getTotal().toString() : "").append(",")
                    .append(dto.getName() == null ? "" : dto.getName()).append("\n");
        }
        // 4. 构建响应头
        HttpHeaders headers = new HttpHeaders();
        String fileName = "购销发票数据报表" + LocalDateTime.now().format(DATE_FORMATTER) + ".csv";
        headers.setContentDispositionFormData("attachment", fileName);
        // 明确CSV格式与UTF-8编码
        headers.setContentType(MediaType.parseMediaType("text/csv; charset=UTF-8"));
        // 5. 返回响应
        byte[] csvBytes = csvBuilder.toString().getBytes(StandardCharsets.UTF_8);
        return new ResponseEntity<>(csvBytes, headers, HttpStatus.OK);
    }
}
