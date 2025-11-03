package com.zeroone.star.finance.service.impl.tradeexpense;

import cn.hutool.core.date.DateTime;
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
import java.util.List;

@Service
public class TradeExpenseServiceImpl implements TradeExpenseService {
    @Resource
    private TradeExpenseMapper tradeExpenseMapper;
    @Resource
    private EasyExcelComponent excel;

    @Override
    public PageDTO<TradeExpenseResponseDTO> queryTradeExpensePage(TradeExpenseQuery query) {
        return tradeExpenseMapper.queryTradeExpensePage(query);
    }

    @Override
    public PageDTO<TradeExpenseReportDTO> queryTradeExpenseReportPage(BillQuery query) {
        return tradeExpenseMapper.queryTradeExpenseReportPage(query);
    }

    @Override
    public List<OceInfoDTO> getSettles(List<Integer> ids) {
        return tradeExpenseMapper.getSettles(ids);
    }

    @Override
    @SneakyThrows
    public ResponseEntity<byte[]> exportBillExcel() {
        //处理数据
        List<TradeExpenseDO> TradeExpenseDOs=tradeExpenseMapper.queryTradeExpenseAll();
        // 定义输出流
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        // 生成Excel
        excel.export("用户信息", out, TradeExpenseDO.class, TradeExpenseDOs);
        // 响应给前端
        HttpHeaders headers = new HttpHeaders();
        String filename = "rep-" + DateTime.now().toString("yyyyMMddHHmmss") + ".xlsx";
        headers.setContentDispositionFormData("attachment", filename);
        headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
        ResponseEntity<byte[]> res = new ResponseEntity<>(out.toByteArray(), headers, HttpStatus.CREATED);
        out.close();
        return res;
    }

}
