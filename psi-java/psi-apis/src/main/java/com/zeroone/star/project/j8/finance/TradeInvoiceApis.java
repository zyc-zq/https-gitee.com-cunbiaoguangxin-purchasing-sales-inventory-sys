package com.zeroone.star.project.j8.finance;

import com.zeroone.star.project.dto.j8.finance.InvoiceExportResultDTO;
import com.zeroone.star.project.vo.JsonVO;
import org.springframework.web.bind.annotation.GetMapping;

import javax.servlet.http.HttpServletResponse;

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
     * 导出发票数据为 Excel
     */
    public JsonVO<InvoiceExportResultDTO> exportExcel();

    /**
     * 导出发票数据为 CSV
     */
    public JsonVO<InvoiceExportResultDTO> exportCsv( ) ;
}
