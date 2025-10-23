package com.zeroone.star.project.query.j8.finance;

import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PurchaseSaleInvoiceQueryDTO {


    // 供应商
    @ApiModelProperty(value = "供应商",example="强盛集团")
    private String supplier;
    // 客户
    @ApiModelProperty(value = "客户",example="王总")
    private String customer;
    // 单据编号
    @ApiModelProperty(value = "单据编号",example="123452345")
    private String documentNumber;
    // 发票状态（如未开票等）
    @ApiModelProperty(value = "发票状态（如未开票等）",example="未开发票")
    private String invoiceStatus;
    // 开始时间
    @ApiModelProperty(value = "开始时间",example="2025-09-01")
    private String startTime;
    // 结束时
    @ApiModelProperty(value = "结束时间",example="2025-10-22")
    private String endTime;
    // 单据类
    @ApiModelProperty(value = "单据类",example="其他")
    private String documentType;
}
