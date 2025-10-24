package com.zeroone.star.project.dto.j8.finance.otherexpense;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

/**
 * 其他支出单详情信息
 * <p>
 * 涉及数据库表：<b>oce_info,oce_bill</b>
 * </p>
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ApiModel("其他支出单详情信息")
public class OtherExpenseInfoDTO {

    @ApiModelProperty(value = "支出单详情信息ID", example = "info01")
    private String id;

    @ApiModelProperty(value = "对应支出单的ID", example = "test1")
    private String pid;

    @ApiModelProperty(value = "所属费用", example = "x1")
    private String source;

    @ApiModelProperty(value = "收支类型", example = "x2")
    private String iet;

    @ApiModelProperty(value = "结算金额", example = "1234.56")
    private BigDecimal money;

    @ApiModelProperty(value = "备注信息", example = "备注test")
    private String data;

    @ApiModelProperty(
            value = "核销详情列表",
            example = "[{\"id\": \"bill01\", \"name\": \"学习\", \"type\": \"X001\", \"source\": \"CGD20251021001\", \"time\": \"2025-10-21 10:30:00\", \"money\": 150.00}]"
    )
    List<OtherExpenseBillDTO> ietData;
}
