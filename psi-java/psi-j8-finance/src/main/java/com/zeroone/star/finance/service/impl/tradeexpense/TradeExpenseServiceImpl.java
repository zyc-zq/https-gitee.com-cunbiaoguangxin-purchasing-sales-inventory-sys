package com.zeroone.star.finance.service.impl.tradeexpense;

import cn.hutool.core.date.DateTime;
import com.alibaba.fastjson.JSON;
import com.zeroone.star.finance.mapper.tradeexpense.TradeExpenseMapper;
import com.zeroone.star.finance.service.tradeexpense.TradeExpenseService;
import com.zeroone.star.project.components.easyexcel.EasyExcelComponent;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j8.finance.otherexpense.OceBillDTO;
import com.zeroone.star.project.dto.j8.finance.tradeexpense.TradeExpenseResponseDTO;
import com.zeroone.star.project.query.j8.finance.tradeexpense.TradeExpenseQuery;
import lombok.SneakyThrows;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.io.ByteArrayOutputStream;
import java.util.List;

@Service
public class TradeExpenseServiceImpl implements TradeExpenseService {
    @Resource
    private TradeExpenseMapper tradeExpenseMapper;
    @Resource
    private EasyExcelComponent easyExcel;

    @Override
    public PageDTO<TradeExpenseResponseDTO> queryTradeExpensePage(TradeExpenseQuery query) {
        return tradeExpenseMapper.queryTradeExpensePage(query);
    }

    /**
     * 5.导出报表数据（购销费用报表）
     *
     * @return 报表
     */
    @Override
    @SneakyThrows
    public ResponseEntity<byte[]> exportReportData(String date) {
        //处理数据
        List<TradeExpenseResponseDTO> tradeExpenseResponseDTOS = JSON.parseArray(date, TradeExpenseResponseDTO.class);
        // 定义输出流
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        // 生成Excel
        easyExcel.export("购销费用", out, TradeExpenseResponseDTO.class, tradeExpenseResponseDTOS);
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
