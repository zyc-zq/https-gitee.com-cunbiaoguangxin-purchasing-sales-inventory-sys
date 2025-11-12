package com.zeroone.star.finance.service;

import com.zeroone.star.finance.entity.Invoice;
import com.baomidou.mybatisplus.extension.service.IService;
import com.zeroone.star.project.dto.j8.finance.tradeinvoice.PurchaseSaleInvoiceDTO;
import com.zeroone.star.project.dto.j8.finance.tradeinvoice.TradeInvoiceReportDTO;
import com.zeroone.star.project.query.j8.finance.tradeinvoice.PurchaseSaleInvoiceReportQuery;
import org.springframework.http.ResponseEntity;

import java.util.List;

/**
 * <p>
 * 发票详情 服务类
 * </p>
 *
 * @author 幻風
 * @since 2025-10-24
 */
public interface IInvoiceService extends IService<Invoice> {
    public List<TradeInvoiceReportDTO> exportReportExcel(PurchaseSaleInvoiceReportQuery purchaseSaleInvoiceReportQuery);
}
