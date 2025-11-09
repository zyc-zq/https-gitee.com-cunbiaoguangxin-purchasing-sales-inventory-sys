package com.zeroone.star.finance.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.zeroone.star.finance.entity.Invoice;
import com.zeroone.star.finance.entity.InvoiceExportDTO;
import com.zeroone.star.finance.mapper.InvoiceMapper;
import com.zeroone.star.finance.mapper.SellMapper;
import com.zeroone.star.finance.service.IInvoiceService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zeroone.star.project.components.easyexcel.EasyExcelComponent;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j8.finance.tradeinvoice.TradeInvoiceDTO;
import com.zeroone.star.project.query.j8.finance.tradeinvoice.TradeInvoiceQuery;
import com.zeroone.star.project.vo.j8.finance.TradeInvoiceVO;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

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
    @Resource
    private SellMapper sellMapper;

    // 日期格式化器
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyyMMddHHmmssS");


    /**
     * 导出购销发票的数据为excel
     * @return ResponseEntity<Object> 下载的地址
     * @throws IOException
     */
    @Override
    public ResponseEntity<Object> exportInvoiceExcel( List<String> Ids ) throws IOException {
        // 1. 查询导出数据
        List<InvoiceExportDTO> exportData = invoiceMapper.getInvoiceExportData(Ids);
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
        public ResponseEntity<Object> exportInvoiceCsv( List<String> Ids) {

        // 1. 查询导出数据
        List<InvoiceExportDTO> exportData = invoiceMapper.getInvoiceExportData(Ids);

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

    /**
     * 获取发票列表（支持条件查询+分页）
     * @param tradeInvoiceQuery 查询参数
     * @return PageDTO<TradeInvoiceVO> 列表
     */
    @Override
    public PageDTO<TradeInvoiceVO> listTradeInvoice(TradeInvoiceQuery tradeInvoiceQuery) {

        // 创建分页对象
        PageHelper.startPage((int) tradeInvoiceQuery.getPageIndex(), (int) tradeInvoiceQuery.getPageSize());

        // 调用自定义的 MyBatis 查询方法
        Page<TradeInvoiceVO> resultPage = invoiceMapper.selectInvoiceWithConditions(tradeInvoiceQuery);



        // 返回分页结果
        return new PageDTO<>(
                tradeInvoiceQuery.getPageIndex(),
                tradeInvoiceQuery.getPageSize(),
                resultPage.getTotal(),
                (long) resultPage.getPages(),
                resultPage.getResult()
                );
    }

    /**
     * 2.开票（新增发票数据）
     * @param tradeInvoiceDTO
     */
    @Override
    @Transactional
    public void addTradeInvoice(TradeInvoiceDTO tradeInvoiceDTO) {
        if (tradeInvoiceDTO == null) {
            //抛出异常
            throw new RuntimeException("发票数据不能为空");
        }
        if(tradeInvoiceDTO.getNumber()==null || tradeInvoiceDTO.getNumber() == ""){
            throw new RuntimeException("发票号码不能为空");
        }

        // 创建发票实体对象
        Invoice invoice = new Invoice();

        BeanUtils.copyProperties(tradeInvoiceDTO, invoice);
        // 执行插入操作
        this.save(invoice);

        //class和单据里面的number产生关联
        //根据type(单据类型(sell/sre/buy/bre))和开票金额去不同表更新里面的invoice字段（通过比较开票金额和单据费用cost的大小）（0:未开票|1:部分开票|2:已开票）
        invoiceMapper.updateOrderWithInvoice(invoice.getClazz(),invoice.getType(),invoice.getMoney());


    }
}
