package com.zeroone.star.project.dto.j4.sale.info;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel("销售退货单详情数据对象")
public class SalesReturnOrderInfo {

    @ApiModelProperty(value = "销售退货单id",example = "1")
    private Integer id;
    @ApiModelProperty(value = "所属销售退货单主表id",example = "2")
    private Integer pid;
    @ApiModelProperty(value = "退货商品id",example = "3")
    private Integer goods;
    @ApiModelProperty(value = "辅助属性",example = "")
    private String attr;
    @ApiModelProperty(value = "单位",example = "个")
    private String unit;
    @ApiModelProperty(value = "仓库id",example = "1")
    private Integer warehouse;
    @ApiModelProperty(value = "批次号",example = "333")
    private String batch;
    @ApiModelProperty(value = "生产日期(是时间戳)",example = "1760889600")
    private Integer mfd;
    @ApiModelProperty(value = "单价",example = "5.0000")
    private BigDecimal price;
    @ApiModelProperty(value = "数量",example = "1.0000")
    private BigDecimal nums;
    @ApiModelProperty(value = "金额",example = "5.0000")
    private BigDecimal total;
    @ApiModelProperty(value = "备注信息",example = "这是退货单备注")
    private String data;
}