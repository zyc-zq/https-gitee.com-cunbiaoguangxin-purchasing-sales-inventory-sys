package com.zeroone.star.finance.mapper;

import com.zeroone.star.finance.entity.Invoice;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j8.finance.tradeinvoice.PurchaseSaleInvoiceDTO;
import com.zeroone.star.project.dto.j8.finance.tradeinvoice.TradeInvoiceReportDTO;
import com.zeroone.star.project.query.j8.finance.tradeinvoice.PurchaseSaleInvoiceReportQuery;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * <p>
 * 发票详情 Mapper 接口
 * </p>
 *
 * @author 幻風
 * @since 2025-10-24
 */
@Mapper
public interface InvoiceMapper extends BaseMapper<Invoice> {
    List<TradeInvoiceReportDTO> selectPage(PurchaseSaleInvoiceReportQuery purchaseSaleInvoiceReportQuery);
}
