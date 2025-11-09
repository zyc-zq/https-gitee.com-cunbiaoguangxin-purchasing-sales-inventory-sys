package com.zeroone.star.finance.mapper.tradeexpense;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zeroone.star.finance.entity.TradeExpenseDO;
import com.zeroone.star.project.dto.j8.finance.tradeexpense.TradeExpenseResponseDTO;
import com.zeroone.star.project.query.j8.finance.tradeexpense.TradeExpenseQuery;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface TradeExpenseMapper{
    Page<TradeExpenseDO> queryTradeExpensePage(@Param("page") Page<TradeExpenseDO> page, @Param("query") TradeExpenseQuery query);

    /**
     * 查询返回购销费用 报表 需要的数据
     * @return
     */
    List<TradeExpenseResponseDTO> getReportData();
}
