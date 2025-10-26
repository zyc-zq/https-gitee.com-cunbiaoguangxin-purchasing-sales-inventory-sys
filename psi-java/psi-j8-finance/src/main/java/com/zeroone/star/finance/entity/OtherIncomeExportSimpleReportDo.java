package com.zeroone.star.finance.entity;

import io.swagger.annotations.ApiModel;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 其他收入单导出简单报表：
 *
 * 涉及到is ice_bill表的字段**
 *所以涉及两个表
 */
@Data
//@ApiModel("其他收入单导出简单报表")
public class OtherIncomeExportSimpleReportDo {

    //只添加一个id字段
    private String id;

//    @ApiModelProperty(value = "所属组织",example = "1")
    private String frame;

//    @ApiModelProperty(value = "客户",example = "2")
    private String customer;

//    @ApiModelProperty(value = "单据时间",example = "2010-05-25 12:30:00")
    private LocalDateTime time;//注意：这里数据库表里面填写的是int类型，但是实际上应该是time的数据类型

//    @ApiModelProperty(value = "单据编号",example = "12345678")
    private String number;

//    @ApiModelProperty(value = "单据金额",example = "1000")
    private BigDecimal total;

//    @ApiModelProperty(value = "实际金额",example = "1000")
    private BigDecimal actual;

    //这个是is ice里面的money
//    @ApiModelProperty(value = "单据收款",example = "1000")//对应数据库表中的实收金额
    private BigDecimal money;

    //is ice_bill表的字段**
//    @ApiModelProperty(value = "核销金额",example = "1000")
    private BigDecimal bill_money;//原来数据库表中对应的字段名字是money

//    @ApiModelProperty(value = "结算账户",example = "8909")
    private String account;

    //
//    @ApiModelProperty(value = "关联人员",example = "张三")
    private String people;

//    @ApiModelProperty(value = "审核状态",example = "1")
    private Integer examine;

//    @ApiModelProperty(value = "核销状态",example = "1")
    private Integer nucleus;


//    @ApiModelProperty(value = "制单人",example = "李四")
    private String user;

//    @ApiModelProperty(value = "备注信息",example = "简单的表单")
    private String data;

}
