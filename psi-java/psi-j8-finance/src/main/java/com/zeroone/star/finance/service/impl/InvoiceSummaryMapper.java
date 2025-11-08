package com.zeroone.star.finance.service.impl;

import com.zeroone.star.finance.entity.InvoiceSummaryView;
import com.zeroone.star.project.dto.j8.finance.tradeinvoice.PurchaseSaleInvoiceDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Mapper(componentModel = "spring")

public interface InvoiceSummaryMapper {


    /**
     * 将InvoiceSummaryView（DO）转换为PurchaseSaleInvoiceDTO（DTO）
     */
    @Mapping(source = "docType", target = "type")
    @Mapping(source = "org", target = "frame")
    @Mapping(source = "contact", target = "businessUnit")
    @Mapping(source = "docDate", target = "time"/*, qualifiedByName = "localDateTimeToString"*/)
    @Mapping(source = "docNum", target = "number")
    @Mapping(source = "invoiceStatus", target = "invoice")
    @Mapping(source = "totalAmount", target = "total")
    @Mapping(source = "invoicedAmount", target = "money")
    @Mapping(source = "uninvoicedAmount", target = "uninvoicedAmount")
    PurchaseSaleInvoiceDTO toDTO(InvoiceSummaryView invoiceDO);

    /**
     * 转换器：LocalDateTime转String（处理单据时间格式）
     */
    @Named("localDateTimeToString")
    default String localDateTimeToString(LocalDateTime dateTime) {
        if (dateTime == null) {
            return null;
        }
        // 按DTO示例的格式（"2025-12-26"）转换，可根据实际需求调整格式
        return dateTime.format(DateTimeFormatter.ISO_LOCAL_DATE);
    }



}
