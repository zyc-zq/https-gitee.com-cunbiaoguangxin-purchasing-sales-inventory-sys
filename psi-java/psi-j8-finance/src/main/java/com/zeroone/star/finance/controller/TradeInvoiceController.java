package com.zeroone.star.finance.controller;

import com.zeroone.star.project.dto.j8.finance.TradeInvoiceDTO;
import com.zeroone.star.project.j8.finance.TradeInvoiceApis;
import com.zeroone.star.project.query.j8.finance.TradeInvoiceQuery;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.project.vo.j8.finance.TradeInvoiceVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/finance")
@Api("资金管理 - 购销发票接口")
public class TradeInvoiceController implements TradeInvoiceApis {
    /**
     * 获取发票列表（支持条件查询 + 分页）
     * @param tradeInvoiceQuery 查询参数
     * @return 发票列表
     */
    @GetMapping("/list")
    @ApiOperation("获取发票列表")
    public JsonVO<List<TradeInvoiceVO>> getTradeInvoice(TradeInvoiceQuery tradeInvoiceQuery) {
        //TODO 获取发票列表逻辑
        return null;
    }
    /**
     * 开票（新增发票数据）
     * @param tradeInvoiceDTO 发票数据
     * @return 新增发票结果
     */
    @PostMapping("/add")
    @ApiOperation("开票")
    public JsonVO<String> addTradeInvoice(TradeInvoiceDTO tradeInvoiceDTO) {
        //TODO 开票逻辑
        return null;
    }
}
