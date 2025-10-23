package com.zeroone.star.finance.controller;

import com.zeroone.star.finance.service.tradeexpense.TradeExpenseService;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j8.finance.tradeexpense.TradeExpenseResponseDTO;
import com.zeroone.star.project.j8.finance.TradeExpenseApis;
import com.zeroone.star.project.query.j8.tradeexpense.TradeExpenseQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@RestController
@RequestMapping("/finance/trade/expense")
@Api(tags = "购销费用接口")
public class TradeExpenseController implements TradeExpenseApis {

    @Resource
    private TradeExpenseService tradeExpenseService;

    @GetMapping(value = "/qurey/page")
    @ApiOperation(value = "查询购销费用分页列表")
    @Override
    public JsonVO<PageDTO<TradeExpenseResponseDTO>> queryTradeExpensePage(TradeExpenseQuery query) {
        return JsonVO.success(tradeExpenseService.queryTradeExpensePage(query));
    }
}
