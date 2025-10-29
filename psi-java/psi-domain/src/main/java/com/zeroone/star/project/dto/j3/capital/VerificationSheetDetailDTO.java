package com.zeroone.star.project.dto.j3.capital;

import com.zeroone.star.project.vo.j3.capital.SourceData;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.NotBlank;
import java.math.BigDecimal;
import java.util.Map;

@Data
@ApiModel("核销单详情DTO")
public class VerificationSheetDetailDTO {
    /**
     * 核销单id
     */
    @ApiModelProperty(value = "核销单详情id", example = "1572864789012345678")
    @NotBlank(message = "核销单详情id不能为空")
    private String id;
    /**
     * 所属id
     */
    @ApiModelProperty(value = "所属id", example = "1572864789012345678")
    @NotBlank(message = "所属id不能为空")
    private String pid;
    /**
     * 关联单据
     */
    @ApiModelProperty(value = "关联单据", example = "32")
    @NotBlank(message = "关联单据不能为空")
    private String source;
    /**
     * 核销类型
     */
    @ApiModelProperty(value = "核销类型", example = "cia")
    @NotBlank(message = "核销类型不能为空")
    private String bill;
    /**
     * 单据类型
     */
    @ApiModelProperty(value = "单据类型", example = "imy")
    @NotBlank(message = "单据类型不能为空")
    private String mold;
    /**
     * 核销金额
     */
    @ApiModelProperty(value = "核销金额", example = "100.00")
    @NotBlank(message = "核销金额不能为空")
    @DecimalMin(value = "0.0", inclusive = true, message = "核销金额不能小于0")
    private BigDecimal money;

    /**
     * 扩展信息
     */
    @ApiModelProperty(value = "扩展信息")
    @NotBlank(message = "扩展信息不能为空")
    private Map<String, String> extension;

    /**
     * 关联单据数据
     */
    @ApiModelProperty(value = "关联单据数据")
    @NotBlank(message = "关联单据数据不能为空")
    private SourceData sourceData;
}
