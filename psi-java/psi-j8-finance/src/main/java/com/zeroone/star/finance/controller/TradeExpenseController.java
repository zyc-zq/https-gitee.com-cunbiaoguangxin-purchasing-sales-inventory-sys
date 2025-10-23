package com.zeroone.star.finance.controller;

import com.zeroone.star.finance.service.tradeexpense.TradeExpenseService;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j8.finance.tradeexpense.TradeExpenseResponseDTO;
import com.zeroone.star.project.j8.finance.TradeExpense;
import com.zeroone.star.project.query.j8.tradeexpense.TradeExpenseQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * 购销费用接口
 * ---------------------------------
 * 功能模块：
 * 1. 获取费用列表（支持条件查询 + 分页）
 * 2. 获取结算单数据
 * 3. 导出费用数据（Excel/CSV）
 * 4. 获取购销费用报表（支持条件查询 + 分页）
 * 5. 导出报表数据（Excel/CSV）
 */
@RestController
@RequestMapping("/finance/trade/expense")
@Api(tags = "购销费用接口")
public class TradeExpenseController implements TradeExpense {

    @Resource
    private TradeExpenseService tradeExpenseService;

    /**
     * 1. 获取费用列表（支持条件查询 + 分页）
     *
     * @param query 条件查询对象
     * @return 查询结果
     */
    @GetMapping(value = "/qurey/page")
    @ApiOperation(value = "查询购销费用分页列表")
    public JsonVO<PageDTO<TradeExpenseResponseDTO>> queryTradeExpensePage(TradeExpenseQuery query) {
        return JsonVO.success(tradeExpenseService.queryTradeExpensePage(query));
    }

    /**
     * 5.导出报表数据
     *
     * @return 报表
     */
    @GetMapping("/export")
    @ApiOperation("导出报表数据")
    public ResponseEntity<byte[]> exportReportData() {
        // TODO: 导出报表数据逻辑
        return null;
    }
}
