package com.zeroone.star.finance.service.tradeexpense;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j8.finance.TradeExpenseResponseDTO;
import com.zeroone.star.project.query.j8.finance.TradeExpenseQuery;

public interface TradeExpenseService {
    PageDTO<TradeExpenseResponseDTO> queryTradeExpensePage(TradeExpenseQuery query);
}
