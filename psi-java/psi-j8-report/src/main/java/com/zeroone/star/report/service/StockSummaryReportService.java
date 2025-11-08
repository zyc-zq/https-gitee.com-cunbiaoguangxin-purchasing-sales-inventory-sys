package com.zeroone.star.report.service;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j8.report.wss_KazamataNeri.StockSummaryReportDTO;
import com.zeroone.star.project.query.j8.report.StockSummaryReportQuery;
import com.zeroone.star.project.vo.JsonVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;


public interface StockSummaryReportService {
    JsonVO<PageDTO<StockSummaryReportDTO>> listGoodsReceiptAndDispatchSummary(StockSummaryReportQuery stockSummaryReportQuery);

    List<StockSummaryReportDTO> exportWssExcel(StockSummaryReportQuery stockSummaryReportQuery);
}
