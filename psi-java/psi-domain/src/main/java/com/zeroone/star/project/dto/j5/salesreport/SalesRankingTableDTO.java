package com.zeroone.star.project.dto.j5.salesreport;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.experimental.Accessors;

import java.math.BigDecimal;

@Data
@ApiModel("销售排行报表数据对象")
@Accessors(chain = true)
public class SalesRankingTableDTO {
    @ApiModelProperty(value = "商品名称",example = "电脑")
    private String productName;
    @ApiModelProperty(value = "辅助属性",example = "辅助属性")
    private String auxiliaryAttribute;
    @ApiModelProperty(value = "商品编号",example = "123313")
    private String productNumber;
    @ApiModelProperty(value = "规格型号",example = "超大杯")
    private String specificationModel;
    @ApiModelProperty(value = "单位",example = "个")
    private String unit;
    @ApiModelProperty(value = "数量",example = "12")
    private Integer quantity;
    @ApiModelProperty(value = "折扣额",example = "0.2")
    private BigDecimal discountAmount;
    @ApiModelProperty(value = "税额",example = "0.2")
    private BigDecimal taxAmount;
    @ApiModelProperty(value = "价税合计",example = "0.2")
    private BigDecimal totalAmountWithTax;
    @ApiModelProperty(value = "成本",example = "2.5")
    private BigDecimal cost;
    @ApiModelProperty(value = "总成本",example = "2.5")
    private BigDecimal totalCost;
    @ApiModelProperty(value = "毛利润",example = "50")
    private BigDecimal grossProfit;
    @ApiModelProperty(value = "毛利率",example = "0.24")
    private BigDecimal grossProfitMargin;

}
