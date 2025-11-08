package com.zeroone.star.finance.service.tradeexpense;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j8.finance.tradeexpense.OceInfoDTO;
import com.zeroone.star.project.dto.j8.finance.tradeexpense.TradeExpenseReportDTO;
import com.zeroone.star.project.dto.j8.finance.tradeexpense.TradeExpenseResponseDTO;
import com.zeroone.star.project.query.j8.finance.tradeexpense.BillQuery;
import com.zeroone.star.project.query.j8.finance.tradeexpense.TradeExpenseQuery;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

public interface TradeExpenseService {
    PageDTO<TradeExpenseResponseDTO> queryTradeExpensePage(TradeExpenseQuery query);

    PageDTO<TradeExpenseReportDTO> queryTradeExpenseReportPage(BillQuery query);

    List<OceInfoDTO> getSettles(List<String> ids);

    ResponseEntity<byte[]> exportBillExcel(List<String> ids);
}
