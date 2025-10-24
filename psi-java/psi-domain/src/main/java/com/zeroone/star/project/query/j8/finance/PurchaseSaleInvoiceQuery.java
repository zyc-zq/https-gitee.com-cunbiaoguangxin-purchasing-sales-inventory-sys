package com.zeroone.star.project.query.j8.finance;

import com.zeroone.star.project.query.PageQuery;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PurchaseSaleInvoiceQuery extends PageQuery {


    // 供应商
    @ApiModelProperty(value = "供应商",example="强盛集团")
    private String supplier;
    // 客户
    @ApiModelProperty(value = "客户",example="王总")
    private String customer;
    // 单据编号
    @ApiModelProperty(value = "单据编号",example="123452345")
    private String documentNumber;
    // 单据类型

    @ApiModelProperty(value = "单据类型", example="##")
    private String type;

    // 开始时间
    @ApiModelProperty(value = "开始时间",example="2025-09-01")
    private String startTime;
    // 结束时间
    @ApiModelProperty(value = "结束时间",example="2025-10-22")
    private String endTime;
    // 发票号码
    @ApiModelProperty(value = "发票号码",example="其他")
    private String Number;                                    //自定义
    // 发票抬头
    @ApiModelProperty(value = "发票抬头",example="其他")
    private String invoiceTitle;                             //自定义
}
