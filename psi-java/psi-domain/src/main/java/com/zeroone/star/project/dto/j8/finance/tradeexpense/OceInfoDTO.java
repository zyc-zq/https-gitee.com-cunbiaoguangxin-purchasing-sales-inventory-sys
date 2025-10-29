package com.zeroone.star.project.dto.j8.finance.tradeexpense;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

@Data
@ApiModel(value = "OceInfoDTO", description = "获取结算单数据DTO")
public class OceInfoDTO {
    @ApiModelProperty(value = "oce_info主键")
    private String id;

    @ApiModelProperty(value = "支出类别",example = "生活")
    private String source;  //需联表查询

    @ApiModelProperty(value = "支出类别",example = "生活")
    private String expenseType;

    @ApiModelProperty(value = "结算金额",example = "生活")
    private BigDecimal money;

    @ApiModelProperty(value = "备注信息",example = "生活")
    private String data;
}
