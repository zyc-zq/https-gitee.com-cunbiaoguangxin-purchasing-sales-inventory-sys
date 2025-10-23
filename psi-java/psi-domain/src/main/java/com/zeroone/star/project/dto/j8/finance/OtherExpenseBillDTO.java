package com.zeroone.star.project.dto.j8.finance;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;


/**
 * 其他支出单核销详情DTO
 * <p>
 * 涉及数据库表：<b>oce_bill</b>
 * </p>
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ApiModel("其他支出单核销详情DTO")
public class OtherExpenseBillDTO {

    @ApiModelProperty(value = "支出单核销详情ID", example = "bill01")
    private String id;

    @ApiModelProperty(value = "支出类别", example = "学习")
    private String name;

    @ApiModelProperty(value = "核销类型", example = "x1")
    private String type;

    @ApiModelProperty(value = "关联单据编号", example = "CGD20251021001")
    private String source;

    @ApiModelProperty(value = "单据时间", example = "2025-10-21 10:30:00")
    private String time;

    @ApiModelProperty(value = "核销金额", example = "150.00")
    private BigDecimal money;
}
