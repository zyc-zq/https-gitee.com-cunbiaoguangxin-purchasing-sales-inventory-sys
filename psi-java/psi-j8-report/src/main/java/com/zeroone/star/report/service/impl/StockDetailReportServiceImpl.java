package com.zeroone.star.report.service.impl;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j8.report.wss_KazamataNeri.StockSummaryReportDTO;
import com.zeroone.star.project.query.j8.report.StockDetailReportQuery;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.project.vo.j8.report.StockDetailReportVO;
import com.zeroone.star.report.service.StockDetailReportService;
import org.springframework.stereotype.Service;

@Service
public class StockDetailReportServiceImpl implements StockDetailReportService {

    @Override
    public JsonVO<PageDTO<StockDetailReportVO>> listStockDetail(StockDetailReportQuery stockDetailReportQuery) {
        return null;
    }
}
