package com.zeroone.star.project.query.j8.finance;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.zeroone.star.project.query.PageQuery;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDate;

/**
 * 发票(条件+分页)查询数据对象
 */
@Data
@ApiModel("其他支出单查询参数")
public class TradeInvoiceQuery extends PageQuery {
    @ApiModelProperty(value = "供应商", example = "供应商001")
    private String supplier;
    @ApiModelProperty(value = "客户id", example = "供应商001")
    private String customer;
    @ApiModelProperty(value = "单据编号", example = "QTZCD2510201810404")
    private String number;
    @ApiModelProperty(value = "查询起始时间", example = "2025-09-03")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate startDate;
    @ApiModelProperty(value = "查询截止时间", example = "2025-10-24")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate endDate;
    @ApiModelProperty(value = "开票状态", example = "1")
    private String invoiceStatus;//存疑
    @ApiModelProperty(value = "单据类型", example = "0")
    private String type;



}
