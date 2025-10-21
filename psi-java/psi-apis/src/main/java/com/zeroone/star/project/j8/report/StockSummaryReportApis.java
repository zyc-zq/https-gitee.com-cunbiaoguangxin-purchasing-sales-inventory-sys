package com.zeroone.star.project.j8.report;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j8.report.wss_KazamataNeri.WssDTO;
import com.zeroone.star.project.vo.JsonVO;

/**
 * 商品收发汇总报表接口
 * - 获取报表（支持条件查询 + 分页）
 * - 导出数据（Excel / CSV）
 */
public interface StockSummaryReportApis {
    /**
     * 查询商品收发汇总表
     * @param wssQuery
     * @return
     */
    JsonVO<PageDTO<WssDTO>> listGoodsReceiptAndDispatchSummaryApis(WssQuery wssQuery);
}
