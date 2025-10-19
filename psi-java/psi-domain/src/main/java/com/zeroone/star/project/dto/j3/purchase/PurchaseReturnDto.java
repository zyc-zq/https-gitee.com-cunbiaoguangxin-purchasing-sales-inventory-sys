package com.zeroone.star.project.dto.j3.purchase;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @Author: 景旭
 * @CreateTime: 2025-10-18
 * @Description: 采购退货单 DTO对象
 * @Version: 1.0
 */
@ApiModel("更新退货订单-参数列表")
@Data
public class PurchaseReturnDto {
    //    @ApiModelProperty(value = "所属组织")
//    private String frame;
//    @ApiModelProperty(value = "供应商")
//    private String supplier;
//    @ApiModelProperty(value = "单据时间")
//    private LocalDateTime time;
//    @ApiModelProperty(value = "单据编号")
//    private String number;
//    @ApiModelProperty(value = "单据金额")
//    private BigDecimal total;
//    @ApiModelProperty(value = "实际金额")
//    private BigDecimal actual;
//    @ApiModelProperty(value = "单据收款")
//    private BigDecimal money;
//    @ApiModelProperty(value = "核销金额")
//    // 此字段对应核销详细表的核销金额字段
//    private BigDecimal writeOffMoney;
//    @ApiModelProperty(value = "单据费用")
//    private BigDecimal cost;
//    @ApiModelProperty(value = "关联人员")
//    private String people;
//    @ApiModelProperty(value = "审核状态")
//    private Byte examine;
//    @ApiModelProperty(value = "核销状态")
//    private Byte nucleus;
//    @ApiModelProperty(value = "费用状态")
//    private Byte cse;
//    @ApiModelProperty(value = "发票状态")
//    private Byte invoice;
//    @ApiModelProperty(value = "核对状态")
//    private Byte check;
//    @ApiModelProperty(value = "制单人")
//    private String user;
//    @ApiModelProperty(value = "备注信息")
//    private String data;
    @ApiModelProperty(value = "商品名称")
    private String goods;
    @ApiModelProperty(value = "辅助属性")
    private String attr;
    @ApiModelProperty(value = "单位")
    private String unit;
    @ApiModelProperty(value = "仓库")
    private String warehouse;
    @ApiModelProperty(value = "单价")
    private BigDecimal price;
    @ApiModelProperty(value = "数量")
    private BigDecimal nums;
    @ApiModelProperty(value = "金额")
    private BigDecimal total;
    @ApiModelProperty(value = "税率")
    private BigDecimal tax;
    @ApiModelProperty(value = "税额")
    private BigDecimal tat;
    @ApiModelProperty(value = "价税合计")
    private BigDecimal tpt;
    @ApiModelProperty(value = "备注信息")
    private String data;
}
