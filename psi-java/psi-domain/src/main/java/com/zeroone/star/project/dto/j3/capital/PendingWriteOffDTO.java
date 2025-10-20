package com.zeroone.star.project.dto.j3.capital;

import cn.hutool.core.date.DateTime;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * <p>
 * 待核销单DTO
 * </p>
 *
 * @author 简单点
 * @since 2025-10-19
 */
@Data
@ApiModel("待核销单DTO")
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PendingWriteOffDTO {
    @ApiModelProperty(value = "核销单编号",example = "SKD2509231616598")
    private String frame;

    @ApiModelProperty(value = "单据时间",example = "2025-10-19")
    private LocalDate time;

    @ApiModelProperty(value = "单据编号",example = "SKD2509231616598")
    private String number;

    @ApiModelProperty(value = "核销单类型",example = "1")
    private Integer type;

    @ApiModelProperty(value = "核销金额",example = "1000.00")
    private BigDecimal money;
}
