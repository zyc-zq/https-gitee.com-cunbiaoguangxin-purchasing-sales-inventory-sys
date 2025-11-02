package com.zeroone.star.project.dto.j3.purchase;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

/**
 * <p>
 * 核销单DTO
 * </p>
 *
 * @author 简单点
 * @since 2025-10-19
 */
@Data
@ApiModel("采购退货单报表DTO")
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PurchaseReturnDetailReportDTO {
    //bre+goods+bre_info+bre_bill+invoice

    //bre
    @ApiModelProperty(value = "供应商",example = "李四")
    private String supplier;

    //bre
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @ApiModelProperty(value = "单据日期",example = "2025-10-19")
    private LocalDate time;

    //bre
    @ApiModelProperty(value = "单据编号",example = "SKD2509231616598")
    private String number;

    //goods
    @ApiModelProperty(value = "商品名称",example = "A4纸123")
    private String name;

    //goods
    @ApiModelProperty(value = "规格型号",example = "210*297")
    private String spec;

    //bre_info
    @ApiModelProperty(value = "辅助属性",example = " ")
    private String attr;

    //bre_info
    @ApiModelProperty(value = "单位",example = "包")
    private String unit;

    //bre_info
    @ApiModelProperty(value = "仓库",example = "二仓")
    private String warehouse;

    //bre_info
    @ApiModelProperty(value = "单价",example = "20")
    private String price;

    //bre_info
    @ApiModelProperty(value = "数量",example = "1")
    private String nums;

    //bre_info
    @ApiModelProperty(value = "折扣率",example = "0")
    private String discount;

    //bre_info
    @ApiModelProperty(value = "折扣额",example = "0")
    private String dsc;

    //bre_info
    @ApiModelProperty(value = "金额",example = "20")
    private String total;

    //bre_info
    @ApiModelProperty(value = "税率",example = "0")
    private String tax;

    //bre_info
    @ApiModelProperty(value = "税额",example = "0")
    private String tat;

    //bre_info
    @ApiModelProperty(value = "价税合计",example = "20")
    private String tpt;

    //bre_info
    @ApiModelProperty(value = "备注信息",example = " ")
    private String data;

    //bre
    @ApiModelProperty(value = "单据金额",example = "20")
    private String billTotal;

    //bre
    @ApiModelProperty(value = "单据费用",example = "0")
    private String cost;

    //bre
    @ApiModelProperty(value = "实际金额",example = "0")
    private String actual;

    //bre_bill
    @ApiModelProperty(value = "核销金额",example = "0")
    private String money;

    //bre
    @ApiModelProperty(value = "结算账户",example = "中创资金")
    private String account;

    //invoice
    @ApiModelProperty(value = "发票信息",example = "3")
    private String nums02;

    //bre
    @ApiModelProperty(value = "关联人员",example = "NTJK_test_DD001")
    private String people;

    //bre
    @ApiModelProperty(value = "物流信息",example = " ")
    private String logistics;

}
