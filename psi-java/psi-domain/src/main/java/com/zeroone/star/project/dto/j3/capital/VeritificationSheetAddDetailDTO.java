package com.zeroone.star.project.dto.j3.capital;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Map;

@Data
@ApiModel("添加核销单详情DTO")
public class VeritificationSheetAddDetailDTO {
    /**
     * 关联单据
     */
    @ApiModelProperty(value = "关联单据")
    private String source;
    /**
     * 核销类型
     */
    @ApiModelProperty(value = "核销类型")
    private String bill;
    /**
     * 单据类型
     */
    @ApiModelProperty(value = "单据类型")
    private String mold;
    /**
     * 核销金额
     */
    @ApiModelProperty(value = "核销金额")
    private BigDecimal money;
}
