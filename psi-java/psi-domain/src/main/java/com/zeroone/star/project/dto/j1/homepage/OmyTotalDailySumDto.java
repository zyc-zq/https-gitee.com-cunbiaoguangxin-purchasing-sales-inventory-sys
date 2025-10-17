package com.zeroone.star.project.dto.j1.homepage;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.apache.poi.hpsf.Decimal;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@ApiModel("首页-数据概览-付款单统计模型")
public class OmyTotalDailySumDto {
    /**
     * 统计的日期
     */
    @ApiModelProperty(value = "日期")
    LocalDate day;
    /**
    当日所有付款单的总金额
     */
    @ApiModelProperty(value = "当日所有付款单总金额")
    BigDecimal total;
}
