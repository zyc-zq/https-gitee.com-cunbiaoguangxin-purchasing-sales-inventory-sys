package com.zeroone.star.project.dto.j3.capital;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * @Author: a
 * @CreateTime: 2025-10-18
 * @Description: 资金管理-核销单DTO
 * @Version: 1.0
 */
@Data
@ApiModel("核销单DTO")
public class VerificationSheetDTO {

    /**
     * 核销单id
     */
    @ApiModelProperty(value = "核销单id", example = "1572864789012345678")
    @NotBlank(message = "核销单id不能为空")
    private String id;

    /**
     * 所属组织
     */
    @ApiModelProperty(value = "所属组织", example = "暂无")
    @NotBlank(message = "所属组织不能为空")
    private String frame;

    /**
     * 客户
     */
    @ApiModelProperty(value = "客户", example = "25")
    @NotBlank(message = "客户不能为空")
    private String customer;

    /**
     * 供应商
     */
    @ApiModelProperty(value = "供应商", example = "40")
    @NotBlank(message = "供应商不能为空")
    private String supplier;

    /**
     * 单据时间
     */
    @ApiModelProperty(value = "单据时间", example = "2022-01-01")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @NotBlank(message = "单据时间不能为空")
    private Date time;

    /**
     * 单据编号
     */
    @ApiModelProperty(value = "单据编号", example = "HXD20231201001")
    @NotBlank(message = "单据编号不能为空")
    private String number;

    /**
     * 核销类型[0:预收冲应收|1:预付冲应付|2:应收冲应付|3:销退冲销售|4:购退冲采购]
     */
    @ApiModelProperty(value = "核销类型[0:预收冲应收|1:预付冲应付|2:应收冲应付|3:销退冲销售|4:购退冲采购]", example = "0")
    @NotBlank(message = "核销类型不能为空")
    @Pattern(regexp = "^[01234]$", message = "核销类型只能为0、1、2、3、4")
    private Integer type;

    /**
     * 总核金额
     */
    @ApiModelProperty(value = "总核金额", example = "100.00")
    @NotBlank(message = "总核金额不能为空")
    @DecimalMin(value = "0.0", inclusive = true, message = "总核金额不能小于0")
    private BigDecimal pmy;

    /**
     * 总销金额
     */
    @ApiModelProperty(value = "总销金额", example = "100.00")
    @NotBlank(message = "总销金额不能为空")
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
    private String data;

    /**
     * 扩展信息
     */
    @ApiModelProperty(value = "扩展信息", example = "{\"bill\": \"预收\"\"mold\":\"收款单\"}")
    private String more;

    /**
     * 审核状态[0:未审核|1:已审核]
     */
    @ApiModelProperty(value = "审核状态[0:未审核|1:已审核]", example = "0")
    @NotBlank(message = "审核状态不能为空")
    @Pattern(regexp = "^[01]$", message = "审核状态只能为0或1")
    private Integer examine;

    /**
     * 制单人
     */
    @ApiModelProperty(value = "制单人", example = "张三")
    @NotBlank(message = "制单人不能为空")
    private String user;

    /**
     * 核销单详情
     */
    @ApiModelProperty(value = "核销单详情")
    @NotBlank(message = "核销单详情不能为空")
    private List<VerificationSheetDetailDTO> detail;
}
