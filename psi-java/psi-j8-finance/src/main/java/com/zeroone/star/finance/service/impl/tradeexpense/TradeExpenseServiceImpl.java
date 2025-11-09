package com.zeroone.star.finance.service.impl.tradeexpense;

import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zeroone.star.finance.entity.TradeExpenseDO;
import com.zeroone.star.finance.mapper.tradeexpense.TradeExpenseMapper;
import com.zeroone.star.finance.service.tradeexpense.TradeExpenseService;
import com.zeroone.star.project.components.easyexcel.EasyExcelComponent;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j8.finance.tradeexpense.TradeExpenseResponseDTO;
import com.zeroone.star.project.query.j8.finance.tradeexpense.TradeExpenseQuery;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Service
public class TradeExpenseServiceImpl implements TradeExpenseService {
    @Resource
    private EasyExcelComponent excel;
    @Resource
    private TradeExpenseMapper tradeExpenseMapper;
    @Resource
    private MsTradeExpense msTradeExpense;
    // 日期格式化器
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyyMMddHHmmssS");


    @Override
    public PageDTO<TradeExpenseResponseDTO> queryTradeExpensePage(TradeExpenseQuery query) {
        Page<TradeExpenseDO> page = new Page<>(query.getPageIndex(), query.getPageSize());
        Page<TradeExpenseDO> tradeExpensePage = tradeExpenseMapper.queryTradeExpensePage(page, query);
        return PageDTO.create(tradeExpensePage, msTradeExpense::TradeExpenseDO2DTO);
    }

    /**
     * 导出报表数据
     * @return
     * @throws IOException
     */
    @Override
    public ResponseEntity<byte[]> exportReportData() throws IOException {
        // 1. 从数据库查询数据（根据需求调整查询条件）
        List<TradeExpenseResponseDTO> tradeExpenseResponseDTOS = tradeExpenseMapper.getReportData();



        // 2. 处理空数据
        if (CollectionUtils.isEmpty(tradeExpenseResponseDTOS)) {
            tradeExpenseResponseDTOS = new ArrayList<>();
        }
        // 3. 生成Excel
        try (ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            // EasyExcel导出
            excel.export("购销费用报表", out, TradeExpenseResponseDTO.class, tradeExpenseResponseDTOS);

            // 4. 构建响应头
            HttpHeaders headers = new HttpHeaders();
            String fileName = "购销费用报表" + LocalDateTime.now().format(DATE_FORMATTER) + ".xlsx";
            headers.setContentDispositionFormData("attachment", fileName);
            // 指定Excel专用媒体类型
            headers.setContentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"));
            ResponseEntity<byte[]> response = new ResponseEntity<>(out.toByteArray(), headers, HttpStatus.OK);
            //System.err.println(response);
            return response;
        }
    }
}
