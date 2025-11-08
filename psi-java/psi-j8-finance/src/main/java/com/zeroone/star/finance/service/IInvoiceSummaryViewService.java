package com.zeroone.star.finance.service;

import com.zeroone.star.finance.entity.InvoiceSummaryView;
import com.baomidou.mybatisplus.extension.service.IService;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j8.finance.tradeinvoice.PurchaseSaleInvoiceDTO;
import com.zeroone.star.project.query.j8.finance.tradeinvoice.PurchaseSaleInvoiceQuery;
import com.zeroone.star.project.vo.JsonVO;

/**
 * <p>
 * VIEW 服务类
 * </p>
 *
 * @author fy
 * @since 2025-11-03
 */
public interface IInvoiceSummaryViewService extends IService<InvoiceSummaryView> {


    /**
     * 4.获取购销发票报表
     *
     * @param query 条件查询
     * @return 获取购销发票报表
     */
    PageDTO<PurchaseSaleInvoiceDTO> listPurchaseSaleInvoices(PurchaseSaleInvoiceQuery query);

}
