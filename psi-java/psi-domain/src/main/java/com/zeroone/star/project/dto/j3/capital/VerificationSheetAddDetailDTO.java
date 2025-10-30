package com.zeroone.star.project.dto.j3.capital;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.*;
import java.math.BigDecimal;

@Data
@ApiModel("添加核销单详情DTO")
public class VerificationSheetAddDetailDTO {
    /**
     * 关联单据
     */
    @ApiModelProperty(value = "关联单据", example = "1572864789012345678")
    @NotNull(message = "关联单据不能为空")
    private String source;

    /**
     * 核销类型
     */
    @ApiModelProperty(value = "核销类型", example = "cia")
    @NotNull(message = "核销类型不能为空")
    private String bill;

    /**
     * 单据类型
     */
    @ApiModelProperty(value = "单据类型", example = "imy")
    @NotNull(message = "单据类型不能为空")
    private String mold;

    /**
     * 核销金额
     */
    @ApiModelProperty(value = "核销金额", example = "100.00")
    @NotNull(message = "核销金额不能为空")
    @DecimalMin(value = "0.0", inclusive = true, message = "核销金额不能小于0")
    private BigDecimal money;
}
