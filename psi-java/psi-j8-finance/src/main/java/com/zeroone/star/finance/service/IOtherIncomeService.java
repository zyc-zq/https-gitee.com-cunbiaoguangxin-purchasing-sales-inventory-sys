package com.zeroone.star.finance.service;

import org.springframework.http.ResponseEntity;

import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.util.List;

public interface IOtherIncomeService {

    ResponseEntity<byte[]> exportDetailedReportExcel(List<String> iceIds, HttpServletRequest request) throws IOException;
}
