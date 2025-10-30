package com.zeroone.star.finance.controller;

import com.zeroone.star.finance.service.tradeexpense.TradeExpenseService;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j8.finance.tradeexpense.BillDTO;
import com.zeroone.star.project.dto.j8.finance.tradeexpense.BillInfoDTO;
import com.zeroone.star.project.dto.j8.finance.tradeexpense.TradeExpenseResponseDTO;
import com.zeroone.star.project.j8.finance.TradeExpenseApis;
import com.zeroone.star.project.query.j8.finance.tradeexpense.BillQuery;
import com.zeroone.star.project.query.j8.finance.tradeexpense.TradeExpenseQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

@RestController
@RequestMapping("/finance/trade/expense")
@Api(tags = "资金管理 - 购销费用接口")
public class TradeExpenseController implements TradeExpenseApis {
    @Resource
    private TradeExpenseService tradeExpenseService;

    /**
     * 1. 获取费用列表（支持条件查询 + 分页）
     */
    @GetMapping(value = "/query/page")
    @ApiOperation(value = "查询购销费用分页列表")
    public JsonVO<PageDTO<TradeExpenseResponseDTO>> queryTradeExpensePage(TradeExpenseQuery query) {
        return JsonVO.success(tradeExpenseService.queryTradeExpensePage(query));
    }

    /**
     * 2.获取结算单数据
     */
    @GetMapping("/getSettles")
    @ApiOperation("获取结算单数据")
    public JsonVO<List<BillInfoDTO>> getSettles(List<Integer> ids) {
        return null;
    }

    /**
     * 获取购销费用报表（支持条件查询 + 分页）
     */
    @GetMapping("/list")
    @ApiOperation(value = "获取购销费用报表")
    public JsonVO<PageDTO<BillDTO>> listBill(BillQuery query) {
        return null;
    }

    /**
     * 导出费用数据（Excel/CSV）
     */
    @GetMapping(value = "/export/expense", produces = "application/octet-stream")
    @ApiOperation("导出Excel")
    public ResponseEntity<byte[]> exportBillExcel() {
        return null;
    }

    /**
     * 5.导出报表数据
     */
    @GetMapping("/export/report")
    @ApiOperation("导出报表数据")
    public ResponseEntity<byte[]> exportReportData() {
        // TODO: 导出报表数据逻辑
        return null;
    }
}
