package com.zeroone.star.report.service;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j8.report.wss_KazamataNeri.StockSummaryReportDTO;
import com.zeroone.star.project.query.j8.report.StockDetailReportQuery;
import com.zeroone.star.project.vo.JsonVO;

public interface StockDetailReportService {

    JsonVO<PageDTO<StockSummaryReportDTO>> listStockDetail(StockDetailReportQuery stockDetailReportQuery);
}
