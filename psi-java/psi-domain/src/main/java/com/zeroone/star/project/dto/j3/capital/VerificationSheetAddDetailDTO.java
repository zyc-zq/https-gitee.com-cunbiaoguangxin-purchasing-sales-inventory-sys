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

    /**
     * 所属组织
     */
    @ApiModelProperty(value = "所属组织", example = "暂无")
    @NotNull(message = "所属组织不能为空")
    private String frame;

    /**
     * 客户
     */
    @ApiModelProperty(value = "客户", example = "25")
    private String customer;

    /**
     * 供应商
     */
    @ApiModelProperty(value = "供应商", example = "40")
    private String supplier;

    /**
     * 单据时间
     */
    @ApiModelProperty(value = "单据时间", example = "2022-01-01")
    @NotNull(message = "单据时间不能为空")
    private java.util.Date time;

    /**
     * 单据编号
     */
    @ApiModelProperty(value = "单据编号", example = "HXD20231201001")
    @NotNull(message = "单据编号不能为空")
    private String number;

    /**
     * 总核金额
     */
    @ApiModelProperty(value = "总核金额", example = "100.00")
    @DecimalMin(value = "0.0", inclusive = true, message = "总核金额不能小于0")
    private BigDecimal pmy;

    /**
     * 总销金额
     */
    @ApiModelProperty(value = "总销金额", example = "100.00")
    @DecimalMin(value = "0.0", inclusive = true, message = "总销金额不能小于0")
    private BigDecimal smp;

    /**
     * 关联人员
     */
    @ApiModelProperty(value = "关联人员", example = "张三")
    private String people;

    /**
     * 单据附件
     */
    @ApiModelProperty(value = "单据附件", example = "test.png")
    private String file;

    /**
     * 备注信息
     */
    @ApiModelProperty(value = "备注信息", example = "暂无")
    @Size(max = 256, message = "备注信息长度不能超过256个字符")
    private String data;

    /**
     * 扩展信息
     */
    @ApiModelProperty(value = "扩展信息", example = "{\"bill\": \"预收\"\"mold\":\"收款单\"}")
    private String more;

    /**
     * 审核状态[0:未审核|1:已审核]
     */
    @ApiModelProperty(value = "审核状态[0:未审核|1:已审核]")
    @NotNull(message = "审核状态不能为空")
    @Pattern(regexp = "^[01]$", message = "审核状态只能为0或1")
    private Integer examine;

    /**
     * 制单人
     */
    @ApiModelProperty(value = "制单人", example = "张三")
    @NotNull(message = "制单人不能为空")
    private String user;
}
