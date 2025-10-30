package com.zeroone.star.finance.service.impl.tradeexpense;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zeroone.star.finance.entity.TradeExpenseDO;
import com.zeroone.star.finance.mapper.tradeexpense.TradeExpenseMapper;
import com.zeroone.star.finance.service.tradeexpense.TradeExpenseService;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j8.finance.tradeexpense.TradeExpenseResponseDTO;
import com.zeroone.star.project.query.j8.finance.tradeexpense.TradeExpenseQuery;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import com.zeroone.star.project.query.j8.tradeexpense.TradeExpenseQuery;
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
    @Resource
    private MsTradeExpense msTradeExpense;

    @Override
    public PageDTO<TradeExpenseResponseDTO> queryTradeExpensePage(TradeExpenseQuery query) {
        Page<TradeExpenseDO> page = new Page<>(query.getPageIndex(), query.getPageSize());
        Page<TradeExpenseDO> tradeExpensePage = tradeExpenseMapper.queryTradeExpensePage(page, query);
        return PageDTO.create(tradeExpensePage, msTradeExpense::TradeExpenseDO2DTO);
    }
}
