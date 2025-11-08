package com.zeroone.star.project.j8.finance;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j8.finance.tradeinvoice.PurchaseSaleInvoiceDTO;
import com.zeroone.star.project.dto.j8.finance.tradeinvoice.TradeInvoiceDTO;
import com.zeroone.star.project.query.j8.finance.tradeinvoice.PurchaseSaleInvoiceQuery;
import com.zeroone.star.project.query.j8.finance.tradeinvoice.PurchaseSaleInvoiceReportQuery;
import com.zeroone.star.project.query.j8.finance.tradeinvoice.TradeInvoiceQuery;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.project.vo.j8.finance.TradeInvoiceVO;
import org.springframework.http.ResponseEntity;

/**
 * 购销发票接口
 * ---------------------------------
 * 功能模块：
 * 1. 获取发票列表（支持条件查询 + 分页）
 * 2. 开票（新增发票数据）
 * 3. 导出发票数据（Excel/CSV）
 * 4. 获取购销发票报表（支持条件查询 + 分页）
 * 5. 导出报表数据（Excel/CSV）
 */
public interface TradeInvoiceApis {
    /**
     * 1.获取发票列表（支持条件查询 + 分页）
     *
     * @param tradeInvoiceQuery 查询参数
     * @return 发票列表
     */
    JsonVO<PageDTO<PurchaseSaleInvoiceDTO>> getTradeInvoice(TradeInvoiceQuery tradeInvoiceQuery);

    /**
     * 2.开票（新增发票数据）
     *
     * @param tradeInvoiceDTO 发票数据
     * @return 新增发票结果
     */
    JsonVO<String> addTradeInvoice(TradeInvoiceDTO tradeInvoiceDTO);


    /**
     * 3.导出发票数据为 Excel
     */
    JsonVO<byte[]> exportExcel();

    /**
     * 3.导出发票数据为 CSV
     */
    JsonVO<byte[]> exportCsv();

    /**
     * 4.获取购销发票报表
     *
     * @param query 条件查询
     * @return 获取购销发票报表
     */
    JsonVO<PageDTO<PurchaseSaleInvoiceDTO>> listPurchaseSaleInvoices(PurchaseSaleInvoiceQuery query);

    /**
     * 5.导出发票报表数据
     *
     * @return 报表
     */
    ResponseEntity<byte[]> exportInvoiceReportExcel(PurchaseSaleInvoiceReportQuery purchaseSaleInvoiceReportQuery);
}
