package com.zeroone.star.project.dto.j3.purchase;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @Author: 景旭
 * @CreateTime: 2025-10-18
 * @Description: 采购退货单 DTO对象
 * @Version: 1.0
 */
@ApiModel("更新退货订单-参数列表")
@Data
public class PurchaseUpdateDTO {
    @ApiModelProperty(value = "所属订单的 Id")
    private String pid;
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
