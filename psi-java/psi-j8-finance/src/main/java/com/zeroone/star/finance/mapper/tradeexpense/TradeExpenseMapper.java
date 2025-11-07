package com.zeroone.star.finance.mapper.tradeexpense;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zeroone.star.finance.entity.TradeExpenseDO;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j8.finance.tradeexpense.OceInfoDTO;
import com.zeroone.star.project.dto.j8.finance.tradeexpense.TradeExpenseReportDTO;
import com.zeroone.star.project.dto.j8.finance.tradeexpense.TradeExpenseResponseDTO;
import com.zeroone.star.project.query.j8.finance.tradeexpense.BillQuery;
import com.zeroone.star.project.query.j8.finance.tradeexpense.TradeExpenseQuery;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface TradeExpenseMapper{
    //PageDTO<TradeExpenseResponseDTO> queryTradeExpensePage(TradeExpenseQuery query);
    List<TradeExpenseReportDTO> queryTradeExpenseReportPage(@Param("query") BillQuery query,
                                                            @Param("offset") Long offset,
                                                            @Param("pageSize") Long pageSize);

    /**
     * 查询总数
     */
    Long countTradeExpenseReport(BillQuery query);


    //PageDTO<TradeExpenseReportDTO> queryTradeExpenseReportPage(BillQuery query);

    List<OceInfoDTO> getSettles(@Param("ids") List<String> ids);

    //List<TradeExpenseDO> queryTradeExpenseAll();

    Page<TradeExpenseDO> queryTradeExpensePage(@Param("page") Page<TradeExpenseDO> page, @Param("query") TradeExpenseQuery query);


}
