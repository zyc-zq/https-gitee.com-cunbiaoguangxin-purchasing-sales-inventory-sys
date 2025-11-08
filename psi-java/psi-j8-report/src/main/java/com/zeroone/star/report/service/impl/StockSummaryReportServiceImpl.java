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

    @Resource
    EasyExcelComponent excel;

    final String path = "C:\\test.xlsx";

    @Autowired
    private StockSummaryReportMapper stockSummaryReportMapper;

    @Override
    public JsonVO<PageDTO<StockSummaryReportDTO>> listGoodsReceiptAndDispatchSummary(StockSummaryReportQuery stockSummaryReportQuery) {
        StockSummaryReportDTO stockSummaryReportDTO = new StockSummaryReportDTO();

//        List<Warehouse> warehouses = stockSummaryReportMapper.findWareHouse(stockSummaryReportQuery);
//          List<BreDTO> breDTO = stockSummaryReportMapper.findBreByGoods();
//        BuyDTO buyDTO = stockSummaryReportMapper.findBuyByGoods(stockSummaryReportQuery);
//        EntryDTO entryDTO = stockSummaryReportMapper.findEntryByGoods(stockSummaryReportQuery);
//        ExtryDTO extryDTO = stockSummaryReportMapper.findExtryByGoods(stockSummaryReportQuery);
//        RoomDTO roomDTO = stockSummaryReportMapper.findRoomByGoods(stockSummaryReportQuery);
//        SellDTO sellDTO = stockSummaryReportMapper.findSellByGoods(stockSummaryReportQuery);
//        SreDTO sreDTO = stockSummaryReportMapper.findSreByGoods(stockSummaryReportQuery);
//        SwapStorehouseDTO swapStorehouseDTO = stockSummaryReportMapper.findSwapStorehouseByGoods(stockSummaryReportQuery);
//        SwapWarehouseDTO swapWarehouseDTO = stockSummaryReportMapper.findWarehouseByGoods(stockSummaryReportQuery);


//        stockSummaryReportDTO.setWarehouse(stockSummaryReportQuery.getWarehouse());
//        stockSummaryReportDTO.setBreDTO(breDTO);
//        stockSummaryReportDTO.setBuyDTO(buyDTO);
//        stockSummaryReportDTO.setEntryDTO(entryDTO);
//        stockSummaryReportDTO.setExtryDTO(extryDTO);
//        stockSummaryReportDTO.setRoomDTO(roomDTO);
//        stockSummaryReportDTO.setSellDTO(sellDTO);
//        stockSummaryReportDTO.setSreDTO(sreDTO);
//        stockSummaryReportDTO.setSwapStorehouseDTO(swapStorehouseDTO);
//        stockSummaryReportDTO.setSwapWarehouseDTO(swapWarehouseDTO);
//        stockSummaryReportDTO.setWarehouse(stockSummaryReportQuery.getWarehouse());
        Page<StockSummaryReportDTO> page = Page.of(stockSummaryReportQuery.getPage(), stockSummaryReportQuery.getLimit());

        PageDTO<StockSummaryReportDTO> pageDTO = new PageDTO<>();
        pageDTO.setRows(stockSummaryReportMapper.findGoods(stockSummaryReportQuery));
//        PageDTO.create(page);


//        List<StockSummaryReportDTO> pageDTO = stockSummaryReportMapper.findGoods(stockSummaryReportQuery);


        return JsonVO.success(pageDTO);
    }

    @SneakyThrows
    @Override
    @GetMapping
    public ResponseEntity<byte[]> exportWssExcel(StockSummaryReportQuery stockSummaryReportQuery) {
        //获取数据
        List<StockSummaryReportDTO> exportData =  stockSummaryReportMapper.findGoods(stockSummaryReportQuery);

        if (CollectionUtils.isEmpty(exportData)) {
            exportData = new ArrayList<>();
        }



        //定义输出流
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

        // 生成Excel
        System.out.println("excel工具类是否为null：" + (excel == null));
        excel.export("商品收发汇总表", outputStream, StockSummaryReportDTO.class, exportData);

        // 响应给前端
        HttpHeaders headers = new HttpHeaders();
        String fileName = "wss-" + DateTime.now().toString("yyyyMMddHHmmssS") + ".xlsx";
        headers.setContentDispositionFormData("attachment", fileName);
        headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
        ResponseEntity<byte[]> res = new ResponseEntity<>(outputStream.toByteArray(), headers, HttpStatus.CREATED);
        outputStream.close();
        return res;
    }


}
