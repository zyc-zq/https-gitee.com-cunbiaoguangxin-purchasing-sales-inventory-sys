package com.zeroone.star.finance.service.impl;

import com.zeroone.star.finance.entity.InvoiceSummaryView;
import com.zeroone.star.project.dto.j8.finance.tradeinvoice.PurchaseSaleInvoiceDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Mapper(componentModel = "spring")
public interface InvoiceSummaryMapper {

    // 单例实例
    InvoiceSummaryMapper INSTANCE = Mappers.getMapper(InvoiceSummaryMapper.class);

    /**
     * 将InvoiceSummaryView（DO）转换为PurchaseSaleInvoiceDTO（DTO）
     */
    @Mapping(source = "单据类型", target = "type")
    @Mapping(source = "所属组织", target = "frame")
    @Mapping(source = "往来单位", target = "businessUnit")
    @Mapping(source = "单据时间", target = "time"/*, qualifiedByName = "localDateTimeToString"*/)
    @Mapping(source = "单据编号", target = "number")
    @Mapping(source = "发票状态", target = "invoice")
    @Mapping(source = "单据金额", target = "total")
    @Mapping(source = "已开票金额", target = "money")
    @Mapping(source = "未开票金额", target = "uninvoicedAmount")
    PurchaseSaleInvoiceDTO toDTO(InvoiceSummaryView invoiceDO);

    /**
     * 转换器：LocalDateTime转String（处理单据时间格式）
     */
   /* @Named("localDateTimeToString")
    default String localDateTimeToString(LocalDateTime dateTime) {
        if (dateTime == null) {
            return null;
        }
        // 按DTO示例的格式（"2025-12-26"）转换，可根据实际需求调整格式
        return dateTime.format(DateTimeFormatter.ISO_LOCAL_DATE);
    }*/
}