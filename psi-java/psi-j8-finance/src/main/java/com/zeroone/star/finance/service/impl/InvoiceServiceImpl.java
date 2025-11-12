package com.zeroone.star.finance.service.impl;

import cn.hutool.core.date.DateTime;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zeroone.star.finance.entity.Invoice;
import com.zeroone.star.finance.entity.InvoiceSummaryView;
import com.zeroone.star.finance.mapper.InvoiceMapper;
import com.zeroone.star.finance.service.IInvoiceService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zeroone.star.project.components.easyexcel.EasyExcelComponent;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j8.finance.tradeinvoice.PurchaseSaleInvoiceDTO;
import com.zeroone.star.project.dto.j8.finance.tradeinvoice.TradeInvoiceReportDTO;
import com.zeroone.star.project.dto.j8.report.wss_KazamataNeri.StockSummaryReportDTO;
import com.zeroone.star.project.query.j8.finance.tradeinvoice.PurchaseSaleInvoiceQuery;
import com.zeroone.star.project.query.j8.finance.tradeinvoice.PurchaseSaleInvoiceReportQuery;
import lombok.SneakyThrows;
import org.springframework.beans.BeanUtils;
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

/**
 * <p>
 * 发票详情 服务实现类
 * </p>
 *
 * @author 幻風
 * @since 2025-10-24
 */
@Service
public class InvoiceServiceImpl extends ServiceImpl<InvoiceMapper, Invoice> implements IInvoiceService {

    @Autowired
    InvoiceMapper invoiceMapper;

    @Autowired
    InvoiceSummaryViewServiceImpl  invoiceSummaryViewServiceImpl;

    @SneakyThrows
    @Override
    @GetMapping
    public List<TradeInvoiceReportDTO> exportReportExcel(PurchaseSaleInvoiceReportQuery purchaseSaleInvoiceReportQuery) {

        List<TradeInvoiceReportDTO> purchaseSaleInvoiceDTO = invoiceMapper.selectPage(purchaseSaleInvoiceReportQuery);

        List<TradeInvoiceReportDTO> exportData = new ArrayList<>();

        //根据传来的前端勾选的id筛选数据
        for (Integer id : purchaseSaleInvoiceReportQuery.getIds()){
            exportData.add(purchaseSaleInvoiceDTO.get(id));
        }

        return exportData;
    }
}























