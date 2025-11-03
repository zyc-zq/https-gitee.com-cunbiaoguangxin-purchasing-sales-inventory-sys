package com.zeroone.star.finance.entity;

import cn.hutool.core.date.DateTime;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class TradeExpenseDO {
    @ApiModelProperty(value = "is_record主键ID")
    private String id;
    @ApiModelProperty(value = "关联单据主键ID")
    private String clazz;
    @ApiModelProperty(value = "单据类型（如：采购订单、销售订单等）")
    private String documentType;
    /** 所属组织 */
    @ApiModelProperty(value = "所属组织")
    private String organization;

    /** 往来单位 */
    @ApiModelProperty(value = "往来单位")
    private String partnerUnit;

    /** 单据时间（可用作查询区间：开始时间 / 结束时间） */
    @ApiModelProperty(value = "单据时间（可用作查询区间：开始时间 / 结束时间）")
    private LocalDateTime documentDate;

    /** 单据编号 */
    @ApiModelProperty(value = "单据编号")
    private String documentNumber;

    /** 支出类别（如：运输费、包装费、差旅费等） */
    @ApiModelProperty(value = "支出类别（如：运输费、包装费、差旅费等）")
    private String expenseType;

    /** 结算状态（如：已结算、未结算、部分结算） */
    @ApiModelProperty(value = "结算状态（如：已结算、未结算、部分结算）")
    private String settlementStatus;

    /** 金额 */
    @ApiModelProperty(value = "金额")
    private Double amount;

    /** 已结算金额 */
    @ApiModelProperty(value = "已结算金额")
    private Double settledAmount;

    /** 未结算金额 */
    @ApiModelProperty(value = "未结算金额")
    private Double unsettledAmount;

    /** 结算金额 */
    @ApiModelProperty(value = "结算金额")
    private Double settlementAmount;
}