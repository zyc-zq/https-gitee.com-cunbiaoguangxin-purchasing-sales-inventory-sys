package com.zeroone.star.report.service.impl;

import com.alibaba.fastjson.JSON;
import cn.hutool.core.date.DateTime;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zeroone.star.project.components.easyexcel.EasyExcelComponent;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j8.finance.otherexpense.OceBillDTO;
import com.zeroone.star.project.dto.j8.report.wss_KazamataNeri.*;
import com.zeroone.star.project.query.j8.report.StockSummaryReportQuery;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.report.mapper.StockSummaryReport.StockSummaryReportMapper;
import com.zeroone.star.report.service.StockSummaryReportService;
import jdk.nashorn.internal.ir.annotations.Reference;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import javax.annotation.Resource;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
public class StockSummaryReportServiceImpl implements StockSummaryReportService {



    @Autowired
    private StockSummaryReportMapper stockSummaryReportMapper;

    @Override
    public JsonVO<PageDTO<StockSummaryReportDTO>> listGoodsReceiptAndDispatchSummary(StockSummaryReportQuery stockSummaryReportQuery) {
        StockSummaryReportDTO stockSummaryReportDTO = new StockSummaryReportDTO();

        Page<StockSummaryReportDTO> page = Page.of(stockSummaryReportQuery.getPage(), stockSummaryReportQuery.getLimit());

        PageDTO<StockSummaryReportDTO> pageDTO = new PageDTO<>();
        pageDTO.setRows(stockSummaryReportMapper.findGoods(stockSummaryReportQuery));
        PageDTO.create(page);

        return JsonVO.success(pageDTO);
    }



    @SneakyThrows
    @Override
    @GetMapping
    public List<StockSummaryReportDTO> exportWssExcel(StockSummaryReportQuery stockSummaryReportQuery) {
        //获取数据
        List<StockSummaryReportDTO> exportData =  stockSummaryReportMapper.findGoods(stockSummaryReportQuery);

        if (CollectionUtils.isEmpty(exportData)) {
            exportData = new ArrayList<>();
        }

        return exportData;
    }


}
