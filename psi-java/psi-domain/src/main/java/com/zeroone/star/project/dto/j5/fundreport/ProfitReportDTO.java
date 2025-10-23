package com.zeroone.star.project.dto.j5.fundreport;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 利润表信息的每行数据
 * 固定的一页数据无需分页查询参数
 */
@Data
@ApiModel("利润表信息的每行数据")
public class ProfitReportDTO {
    @ApiModelProperty(value = "项目名称", example = "主营业务")
    private String projectName;
    @ApiModelProperty(value = "金额", example = "752959167.71")
    private BigDecimal amount;
}
