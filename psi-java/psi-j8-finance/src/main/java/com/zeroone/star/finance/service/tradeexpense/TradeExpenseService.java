package com.zeroone.star.finance.service.tradeexpense;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j8.finance.tradeexpense.TradeExpenseResponseDTO;
import com.zeroone.star.project.query.j8.finance.tradeexpense.TradeExpenseQuery;
import org.springframework.http.ResponseEntity;

import java.io.IOException;

public interface TradeExpenseService {
    PageDTO<TradeExpenseResponseDTO> queryTradeExpensePage(TradeExpenseQuery query);

    ResponseEntity<byte[]> exportReportData() throws IOException;
}
