package com.zeroone.star.finance.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zeroone.star.finance.entity.BillSnapshot;
import com.zeroone.star.finance.entity.Invoice;
import com.zeroone.star.finance.entity.InvoiceExportDTO;
import com.zeroone.star.finance.mapper.InvoiceMapper;
import com.zeroone.star.finance.mapper.SellMapper;
import com.zeroone.star.finance.service.IInvoiceService;
import com.zeroone.star.project.components.easyexcel.EasyExcelComponent;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j8.finance.tradeinvoice.AddTradeInvoiceDTO;
import com.zeroone.star.project.dto.j8.finance.tradeinvoice.TradeInvoiceDTO;
import com.zeroone.star.project.query.j8.finance.tradeinvoice.TradeInvoiceQuery;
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
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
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
     * 1.获取发票列表（条件查询+分页）
     *
     * @param query 查询参数
     * @return PageDTO<TradeInvoiceVO> 列表
     */
    public PageDTO<TradeInvoiceDTO> listTradeInvoice(TradeInvoiceQuery query) {
        Page<TradeInvoiceDTO> page = new Page<>(query.getPageIndex(), query.getPageSize());
        page.setOptimizeCountSql(false); // 关闭 count 优化
        IPage<TradeInvoiceDTO> result = invoiceMapper.selectInvoiceWithConditions(page, query);
        return PageDTO.create((Page<TradeInvoiceDTO>) result);
    }

    /**
     * 2.开票（新增发票数据）
     *
     * @param dto
     */
    @Transactional(rollbackFor = Exception.class)
    public void addTradeInvoice(AddTradeInvoiceDTO dto) {
        // ------- 0) 基本校验（Controller 已 @Validated，这里保留关键业务校验） -------
        if (dto == null || dto.getInfos() == null || dto.getInfos().isEmpty()) {
            throw new IllegalArgumentException("至少选择一条待开票单据");
        }

        // ------- 1) 合并同一 (type,id) 的多笔金额 -------
        Map<String, BigDecimal> reqMap = new LinkedHashMap<>();
        for (AddTradeInvoiceDTO.Bill b : dto.getInfos()) {
            String type = b.getType().trim();
            String billId = b.getId().trim();
            BigDecimal amt = b.getAmount();
            if (amt == null || amt.compareTo(BigDecimal.ZERO) <= 0) {
                throw new IllegalArgumentException("开票金额必须大于0");
            }
            String key = type + "#" + billId;
            reqMap.merge(key, amt.setScale(4, RoundingMode.HALF_UP),
                    (a, c) -> a.add(c).setScale(4, RoundingMode.HALF_UP));
        }

        // ------- 2) 准备分类型的 ID 列表，便于一次性查询快照 -------
        List<String> buyIds = new ArrayList<>();
        List<String> breIds = new ArrayList<>();
        List<String> sellIds = new ArrayList<>();
        List<String> sreIds = new ArrayList<>();
        for (String key : reqMap.keySet()) {
            String[] p = key.split("#", 2);
            switch (p[0]) {
                case "buy":
                    buyIds.add(p[1]);
                    break;
                case "bre":
                    breIds.add(p[1]);
                    break;
                case "sell":
                    sellIds.add(p[1]);
                    break;
                case "sre":
                    sreIds.add(p[1]);
                    break;
                default:
                    throw new IllegalArgumentException("不支持的单据类型: " + p[0]);
            }
        }

        // ------- 3) 查快照（actual / invStatus / openedAmount） -------
        List<BillSnapshot> snapshots = invoiceMapper.selectBillSnapshot(buyIds, breIds, sellIds, sreIds);
        Map<String, BillSnapshot> snapMap = snapshots.stream()
                .collect(Collectors.toMap(s -> s.getType() + "#" + s.getId(), s -> s));

        // ------- 4) 逐条业务校验 -------
        for (Map.Entry<String, BigDecimal> e : reqMap.entrySet()) {
            String key = e.getKey();
            BigDecimal reqAmt = e.getValue();

            BillSnapshot snap = snapMap.get(key);
            if (snap == null) {
                throw new IllegalArgumentException("单据不存在或类型不匹配: " + key);
            }
            // a) 无需开具（3）禁止再开
            if (Integer.valueOf(3).equals(snap.getInvStatus())) {
                throw new IllegalStateException("单据[" + key + "]标记为“无需开具”，禁止开票");
            }
            BigDecimal actual = snap.getActual() == null ? BigDecimal.ZERO : snap.getActual();
            BigDecimal opened = snap.getOpenedAmount() == null ? BigDecimal.ZERO : snap.getOpenedAmount();

            // b) 已全额开具禁止再开
            if (opened.compareTo(actual) >= 0 || Integer.valueOf(2).equals(snap.getInvStatus())) {
                throw new IllegalStateException("单据[" + key + "]已开完发票，禁止继续开票");
            }
            // c) 不得超开：已开 + 本次 <= actual
            if (opened.add(reqAmt).compareTo(actual) > 0) {
                BigDecimal remain = actual.subtract(opened).max(BigDecimal.ZERO);
                throw new IllegalStateException("单据[" + key + "]可开金额不足，剩余可开：" + remain);
            }
        }

        // ------- 5) 通过校验 -> 生成 Invoice DO 并批量插入 -------
        for (Map.Entry<String, BigDecimal> e : reqMap.entrySet()) {
            String[] p = e.getKey().split("#", 2);
            String type = p[0];
            String billId = p[1];

            Invoice inv = new Invoice();
            inv.setId(UUID.randomUUID().toString().replace("-", ""));
            inv.setType(type);
            inv.setClazz(billId);                 // 注意列名是 `class`
            inv.setTime(dto.getTime());
            inv.setNumber(dto.getNumber());
            inv.setTitle(dto.getTitle());
            inv.setMoney(e.getValue().setScale(4, RoundingMode.HALF_UP));
            inv.setFile(dto.getFile());
            inv.setData(dto.getData());

            int eff = invoiceMapper.insert(inv);
            if (eff != 1) {
                throw new IllegalStateException("插入发票失败: " + type + "/" + billId);
            }
        }
    }

    /**
     * 导出购销发票的数据为excel
     *
     * @return ResponseEntity<Object> 下载的地址
     * @throws IOException
     */
    @Override
    public ResponseEntity<Object> exportInvoiceExcel(List<String> Ids) throws IOException {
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
     * 导出发票的数据为cvs
     *
     * @return ResponseEntity<Object>
     */
    @Override
    public ResponseEntity<Object> exportInvoiceCsv(List<String> Ids) {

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
            csvBuilder.append(dto.getBillType() == null ? "" : dto.getBillType()).append(",").append(dto.getOrg() == null ? "" : dto.getOrg()).append(",").append(dto.getContactUnit() == null ? "" : dto.getContactUnit()).append(",").append(dto.getBillTime() != null ? dto.getBillTime().format(timeFormatter) : "").append(",").append(dto.getBillNumber() == null ? "" : dto.getBillNumber()).append(",").append(dto.getInvoiceStatus() == null ? "" : dto.getInvoiceStatus()).append(",").append(dto.getBillAmount() == null ? "" : dto.getBillAmount()).append(",").append(dto.getInvoicedAmount() == null ? "" : dto.getInvoicedAmount()).append(",").append(dto.getUninvoicedAmount() == null ? "" : dto.getUninvoicedAmount()).append("\n");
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
