package com.zeroone.star.finance.service;

import org.springframework.http.ResponseEntity;

import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.util.List;

public interface IOtherIncomeService {
    // 简表导出：根据 iceIds 聚合后导出一个 Excel
    ResponseEntity<byte[]> exportSimpleReportExcel(List<String> iceIds) throws IOException;

    // 详表导出：根据 iceIds 导出多个 Excel，打包成 ZIP
    ResponseEntity<byte[]> exportDetailedReportExcel(List<String> iceIds, HttpServletRequest request) throws IOException;
}
