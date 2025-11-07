package com.zeroone.star.finance.service.impl.tradeexpense;

import cn.hutool.core.date.DateTime;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.alibaba.excel.write.metadata.WriteTable;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zeroone.star.finance.entity.TradeExpenseDO;
import com.zeroone.star.finance.mapper.tradeexpense.TradeExpenseMapper;
import com.zeroone.star.finance.service.tradeexpense.TradeExpenseService;
import com.zeroone.star.project.components.easyexcel.EasyExcelComponent;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j8.finance.tradeexpense.OceInfoDTO;
import com.zeroone.star.project.dto.j8.finance.tradeexpense.TradeExpenseReportDTO;
import com.zeroone.star.project.dto.j8.finance.tradeexpense.TradeExpenseResponseDTO;
import com.zeroone.star.project.query.j8.finance.tradeexpense.BillQuery;
import com.zeroone.star.project.query.j8.finance.tradeexpense.TradeExpenseQuery;
import lombok.SneakyThrows;
import org.apache.commons.io.output.ByteArrayOutputStream;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class TradeExpenseServiceImpl implements TradeExpenseService {
    @Resource
    private TradeExpenseMapper tradeExpenseMapper;
    @Resource
    private EasyExcelComponent excel;

    /*@Override
    public PageDTO<TradeExpenseResponseDTO> queryTradeExpensePage(TradeExpenseQuery query) {
        return tradeExpenseMapper.queryTradeExpensePage(query);
    }*/

    @Override
    public PageDTO<TradeExpenseResponseDTO> queryTradeExpensePage(TradeExpenseQuery query) {
        return null;
    }

    /*@Override
    public PageDTO<TradeExpenseReportDTO> queryTradeExpenseReportPage(BillQuery query) {
        return tradeExpenseMapper.queryTradeExpenseReportPage(query);
    }*/
    @Override
    public PageDTO<TradeExpenseReportDTO> queryTradeExpenseReportPage(BillQuery query) {
        // 设置默认分页参数
        Long pageNum = query.getPageIndex() > 0 ? query.getPageIndex() : 1;
        Long pageSize = query.getPageSize() > 0 ? query.getPageSize() : 10;

        // 计算offset
        Long offset = (pageNum - 1) * pageSize;

        // 查询总数
        Long total = tradeExpenseMapper.countTradeExpenseReport(query);

        // 查询分页数据
        List<TradeExpenseReportDTO> records = Collections.emptyList();
        if (total != null && total > 0) {
            records = tradeExpenseMapper.queryTradeExpenseReportPage(query, offset, pageSize);
        }

        // 构建分页结果
        return buildPageDTO(records, total, pageNum, pageSize);
    }

    private PageDTO<TradeExpenseReportDTO> buildPageDTO(List<TradeExpenseReportDTO> records, Long total,
                                                        Long pageNum, Long pageSize) {
        PageDTO<TradeExpenseReportDTO> pageDTO = new PageDTO<>();

        // 设置数据列表 - 使用正确的字段名rows
        pageDTO.setRows(records);

        // 设置分页信息 - 使用PageDTO中正确的字段名
        pageDTO.setPageIndex(pageNum != null ? pageNum.longValue() : 1L);
        pageDTO.setPageSize(pageSize != null ? pageSize.longValue() : 10L);
        pageDTO.setTotal(total != null ? total : 0L);

        // 修复计算总页数的逻辑
        if (total != null && pageSize != null && pageSize > 0) {
            long totalPages = (long) Math.ceil((double) total / pageSize);
            pageDTO.setPages(totalPages);
        } else {
            pageDTO.setPages(0L);
        }

        return pageDTO;
    }

    @Override
    public List<OceInfoDTO> getSettles(List<String> ids) {
        return tradeExpenseMapper.getSettles(ids);
    }

    @Override
    @SneakyThrows
    public ResponseEntity<byte[]> exportBillExcel() {
        //处理数据
        long MAX_SIZE = 100_000L;   // 十万条足够就调大
        Page<TradeExpenseDO> page = new Page<>(1, MAX_SIZE);
        TradeExpenseQuery query = new TradeExpenseQuery();   // 全默认
        Page<TradeExpenseDO> allPage = tradeExpenseMapper.queryTradeExpensePage(page, query);
        List<TradeExpenseDO> TradeExpenseDOs = allPage.getRecords();
        // 定义输出流
        ByteArrayOutputStream out = new ByteArrayOutputStream();

        // 生成Excel
        /*excel.export("用户信息", out, TradeExpenseDO.class, TradeExpenseDOs);
        // 响应给前端
        HttpHeaders headers = new HttpHeaders();
        String filename = "rep-" + DateTime.now().toString("yyyyMMddHHmmss") + ".xlsx";
        headers.setContentDispositionFormData("attachment", filename);
        headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
        ResponseEntity<byte[]> res = new ResponseEntity<>(out.toByteArray(), headers, HttpStatus.CREATED);
        out.close();
        return res;*/
        ExcelWriter excelWriter = null;
        try {
            // 创建ExcelWriter
            excelWriter = EasyExcel.write(out).build();
            WriteSheet writeSheet = EasyExcel.writerSheet("购销费用").build();

            // 定义中文表头
            List<List<String>> head = new ArrayList<>();
            head.add(Collections.singletonList("单据类型"));
            head.add(Collections.singletonList("所属组织"));
            head.add(Collections.singletonList("往来单位"));
            head.add(Collections.singletonList("单据时间"));
            head.add(Collections.singletonList("单据编号"));
            head.add(Collections.singletonList("支出类别"));
            head.add(Collections.singletonList("结算状态"));
            head.add(Collections.singletonList("金额"));
            head.add(Collections.singletonList("已结算金额"));
            head.add(Collections.singletonList("未结算金额"));

            // 转换数据
            List<List<Object>> dataList = new ArrayList<>();
            double totalAmount = 0.0;
            double totalSettledAmount = 0.0;
            double totalUnsettledAmount = 0.0;

            for (TradeExpenseDO item : TradeExpenseDOs) {
                List<Object> row = new ArrayList<>();

                // 单据类型映射
                String documentType = item.getDocumentType();
                String chineseDocumentType = "";
                if (documentType != null) {
                    switch (documentType.toLowerCase()) {
                        case "sell": chineseDocumentType = "销售单"; break;
                        case "buy": chineseDocumentType = "采购单"; break;
                        case "sre": chineseDocumentType = "销售退货单"; break;
                        case "bre": chineseDocumentType = "采购退货单"; break;
                        case "swap": chineseDocumentType = "调拨单"; break;
                        case "entry": chineseDocumentType = "入库单"; break;
                        case "exry": chineseDocumentType = "出库单"; break;
                        default: chineseDocumentType = documentType;
                    }
                }
                row.add(chineseDocumentType);

                // 所属组织
                row.add(item.getOrganization() != null ? item.getOrganization() : "默认组织");

                // 往来单位
                row.add(item.getPartnerUnit() != null ? item.getPartnerUnit() : "");

                // 单据时间格式化
                String documentDate = "";
                if (item.getDocumentDate() != null) {
                    LocalDateTime localDateTime = item.getDocumentDate();
                    documentDate = localDateTime.getYear() + "-" +
                            String.format("%02d", localDateTime.getMonthValue()) + "-" +
                            String.format("%02d", localDateTime.getDayOfMonth());
                }
                row.add(documentDate);

                // 单据编号
                row.add(item.getDocumentNumber() != null ? item.getDocumentNumber() : "");

                // 支出类别
                row.add(item.getExpenseType() != null ? item.getExpenseType() : "");

                // 结算状态映射
                String settlementStatus = item.getSettlementStatus();
                String chineseSettlementStatus = "未知";
                if (settlementStatus != null) {
                    switch (settlementStatus) {
                        case "settled": chineseSettlementStatus = "已结算"; break;
                        case "unsettled": chineseSettlementStatus = "未结算"; break;
                        case "partially_settled": chineseSettlementStatus = "部分结算"; break;
                        case "未知": chineseSettlementStatus = "未知"; break;
                        default: chineseSettlementStatus = settlementStatus;
                    }
                }
                row.add(chineseSettlementStatus);

                // 金额
                Double amount = item.getAmount() != null ? item.getAmount() : 0.0;
                row.add(amount);

                // 已结算金额
                Double settledAmount = item.getSettledAmount() != null ? item.getSettledAmount() : 0.0;
                row.add(settledAmount);

                // 未结算金额
                Double unsettledAmount = item.getUnsettledAmount() != null ? item.getUnsettledAmount() : 0.0;
                row.add(unsettledAmount);

                dataList.add(row);

                // 累加金额
                totalAmount += amount;
                totalSettledAmount += settledAmount;
                totalUnsettledAmount += unsettledAmount;
            }

            // 添加"购销费用"大表头行（合并所有列）
            List<Object> titleRow = new ArrayList<>();
            titleRow.add("购销费用");
            // 其余9列为空，用于合并单元格
            for (int i = 1; i < 10; i++) {
                titleRow.add("");
            }

            // 写入表头和数据
            WriteTable writeTable = new WriteTable();
            writeTable.setHead(head);

            // 先写入标题行
            excelWriter.write(Collections.singletonList(titleRow), writeSheet);
            // 再写入数据
            excelWriter.write(dataList, writeSheet, writeTable);

            // 添加总计行
            List<Object> totalRow = new ArrayList<>();
            totalRow.add("总数:" + TradeExpenseDOs.size());
            totalRow.add("单据总金额:" + totalAmount);
            totalRow.add("已结算总金额:" + totalSettledAmount);
            totalRow.add("未结算总金额:" + totalUnsettledAmount);
            // 剩余6列留空
            for (int i = 4; i < 10; i++) {
                totalRow.add("");
            }
            excelWriter.write(Collections.singletonList(totalRow), writeSheet);

        } finally {
            if (excelWriter != null) {
                excelWriter.finish();
            }
        }

// 修改下载文件名
        HttpHeaders headers = new HttpHeaders();
// 修改文件名从"rep-时间戳.xlsx"改为"购销报表费用.xlsx"
        String filename = "购销报表费用.xlsx";
        headers.setContentDispositionFormData("attachment", filename);
        headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
        ResponseEntity<byte[]> res = new ResponseEntity<>(out.toByteArray(), headers, HttpStatus.CREATED);
        out.close();
        return res;

    }

}
