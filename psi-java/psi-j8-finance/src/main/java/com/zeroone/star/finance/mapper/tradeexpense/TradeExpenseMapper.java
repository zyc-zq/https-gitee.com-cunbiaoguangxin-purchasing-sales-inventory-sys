package com.zeroone.star.finance.mapper.tradeexpense;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zeroone.star.finance.entity.TradeExpenseDO;
import com.zeroone.star.project.query.j8.finance.tradeexpense.TradeExpenseQuery;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface TradeExpenseMapper{
    Page<TradeExpenseDO> queryTradeExpensePage(@Param("page") Page<TradeExpenseDO> page, @Param("query") TradeExpenseQuery query);
}
