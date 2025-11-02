package com.zeroone.star.finance.service.impl.tradeexpense;

import com.zeroone.star.finance.mapper.tradeexpense.TradeExpenseMapper;
import com.zeroone.star.finance.service.tradeexpense.TradeExpenseService;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j8.finance.tradeexpense.OceInfoDTO;
import com.zeroone.star.project.dto.j8.finance.tradeexpense.TradeExpenseReportDTO;
import com.zeroone.star.project.dto.j8.finance.tradeexpense.TradeExpenseResponseDTO;
import com.zeroone.star.project.query.j8.finance.tradeexpense.BillQuery;
import com.zeroone.star.project.query.j8.finance.tradeexpense.TradeExpenseQuery;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class TradeExpenseServiceImpl implements TradeExpenseService {
    @Resource
    private TradeExpenseMapper tradeExpenseMapper;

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
}
