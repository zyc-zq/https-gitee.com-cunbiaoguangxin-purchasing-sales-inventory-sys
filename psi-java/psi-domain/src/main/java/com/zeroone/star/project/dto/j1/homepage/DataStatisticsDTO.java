package com.zeroone.star.project.dto.j1.homepage;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * <p>
 * 描述：封装数据统计返回值
 * </p>
 *
 * @author heavydrink
 * @version 1.0.0
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@ApiModel("封装数据统计返回值")
public class DataStatisticsDTO {
    // 日销售额数值
    @ApiModelProperty(value = "日销售额数值", example = "100")
    private Integer daySaleNum;
    // 日销售额比值
    @ApiModelProperty(value = "日销售额比值", example = "200.00%")
    private String daySalePercent;
    // 日销售毛利数值
    @ApiModelProperty(value = "日销售毛利数值", example = "25")
    private Integer daySaleMargin;
    // 日销售毛利比值
    @ApiModelProperty(value = "日销售毛利比值", example = "80.00%")
    private String daySaleMarginPercent;
    // 日销售笔数数值
    @ApiModelProperty(value = "日销售笔数数值", example = "5")
    private Integer daySaleCount;
    // 日销售笔数比值
    @ApiModelProperty(value = "日销售笔数比值", example = "80.00%")
    private String daySaleCountPercent;
    // 日资金收入数值
    @ApiModelProperty(value = "日资金收入数值", example = "5000")
    private Integer dayFundIncome;
    // 日资金收入比值
    @ApiModelProperty(value = "日资金收入比值", example = "100%")
    private String dayFundIncomePercent;
}
