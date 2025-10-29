package com.zeroone.star.finance.service;

import com.zeroone.star.finance.entity.Invoice;
import com.baomidou.mybatisplus.extension.service.IService;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j8.finance.tradeinvoice.TradeInvoiceDTO;
import com.zeroone.star.project.query.j8.finance.tradeinvoice.TradeInvoiceQuery;
import com.zeroone.star.project.vo.j8.finance.TradeInvoiceVO;

/**
 * <p>
 * 发票详情 服务类
 * </p>
 *
 * @author 幻風
 * @since 2025-10-24
 */
public interface IInvoiceService extends IService<Invoice> {

    PageDTO<TradeInvoiceVO> listTradeInvoice(TradeInvoiceQuery tradeInvoiceQuery);

    void addTradeInvoice(TradeInvoiceDTO tradeInvoiceDTO);
}
