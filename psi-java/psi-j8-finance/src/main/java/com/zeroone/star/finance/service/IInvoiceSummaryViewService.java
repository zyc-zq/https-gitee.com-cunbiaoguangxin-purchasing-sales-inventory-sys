package com.zeroone.star.finance.service;

import com.zeroone.star.finance.entity.InvoiceSummaryView;
import com.baomidou.mybatisplus.extension.service.IService;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j8.finance.tradeinvoice.PurchaseSaleInvoiceDTO;
import com.zeroone.star.project.query.j8.finance.tradeinvoice.PurchaseSaleInvoiceQuery;
import com.zeroone.star.project.query.j8.finance.tradeinvoice.TradeInvoiceQuery;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.project.vo.j8.finance.TradeInvoiceVO;

/**
 * <p>
 * VIEW 服务类
 * </p>
 *
 * @author fy
 * @since 2025-10-30
 */
public interface IInvoiceSummaryViewService extends IService<InvoiceSummaryView> {
    PageDTO<PurchaseSaleInvoiceDTO> getTradeInvoice(TradeInvoiceQuery tradeInvoiceQuery);

    PageDTO<PurchaseSaleInvoiceDTO> listPurchaseSaleInvoices(PurchaseSaleInvoiceQuery query);
}
