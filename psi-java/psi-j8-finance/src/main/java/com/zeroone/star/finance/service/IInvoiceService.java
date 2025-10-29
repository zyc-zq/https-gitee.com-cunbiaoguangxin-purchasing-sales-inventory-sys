package com.zeroone.star.finance.service;

import com.zeroone.star.finance.entity.Invoice;
import com.baomidou.mybatisplus.extension.service.IService;
import org.springframework.http.ResponseEntity;

import java.io.IOException;

/**
 * <p>
 * 发票详情 服务类
 * </p>
 *
 * @author 幻風
 * @since 2025-10-24
 */
public interface IInvoiceService extends IService<Invoice> {
    /**
     * 导出购销发票的Excel
     * @return ResponseEntity<Object> 下载的路径
     */
    public ResponseEntity<Object> exportInvoiceExcel() throws IOException;

    ResponseEntity<Object> exportInvoiceCsv();
}
