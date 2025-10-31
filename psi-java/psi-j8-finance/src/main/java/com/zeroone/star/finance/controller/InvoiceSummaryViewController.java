package com.zeroone.star.finance.controller;


import com.zeroone.star.finance.service.IInvoiceSummaryViewService;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j8.finance.tradeinvoice.PurchaseSaleInvoiceDTO;
import com.zeroone.star.project.dto.j8.finance.tradeinvoice.TradeInvoiceDTO;
import com.zeroone.star.project.j8.finance.TradeInvoiceApis;
import com.zeroone.star.project.query.j8.finance.tradeinvoice.PurchaseSaleInvoiceQuery;
import com.zeroone.star.project.query.j8.finance.tradeinvoice.TradeInvoiceQuery;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.project.vo.j8.finance.TradeInvoiceVO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * <p>
 * VIEW 前端控制器
 * </p>
 *
 * @author fy
 * @since 2025-10-30
 */
@RestController
@RequestMapping("/finance/invoice-summary-view")
public class InvoiceSummaryViewController implements TradeInvoiceApis {



    @Resource
   IInvoiceSummaryViewService service;
    @Override
    public JsonVO<PageDTO<PurchaseSaleInvoiceDTO>> getTradeInvoice(TradeInvoiceQuery tradeInvoiceQuery) {
        return  null;
    }

    @Override
    public JsonVO<String> addTradeInvoice(TradeInvoiceDTO tradeInvoiceDTO) {
        return null;
    }

    @Override
    public JsonVO<byte[]> exportExcel() {
        return null;
    }

    @Override
    public JsonVO<byte[]> exportCsv() {
        return null;
    }

    @Override
    public JsonVO<PageDTO<PurchaseSaleInvoiceDTO>> listPurchaseSaleInvoices(PurchaseSaleInvoiceQuery query) {
        return null;
    }

    @Override
    public ResponseEntity<byte[]> exportInvoiceReportExcel() {
        return null;
    }
}

