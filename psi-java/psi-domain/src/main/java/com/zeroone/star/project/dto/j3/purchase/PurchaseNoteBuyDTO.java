package com.zeroone.star.project.dto.j3.purchase;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.*;
import java.math.BigDecimal;

/**
 * 采购单主表数据传输对象（对应is_buy表）
 * @author: TWTW
 * @date: 2025/10/24
 */
@Data
@ApiModel(description = "采购单主表数据传输对象（对应is_buy表）")
public class PurchaseNoteBuyDTO {

    @ApiModelProperty(value = "关联单据|BOR(用这个来确定是否为采购订单传来非零表示生成而来的)", required = true, example = "0")
    @NotNull(message = "关联单据ID不能为空")
    @Min(value = 0, message = "关联单据ID不能小于0") // 允许0（非生成）或正数（生成而来）
    private Integer source;

    @ApiModelProperty(value = "所属组织", required = true, example = "0")
    @NotNull(message = "所属组织不能为空")
    @Min(value = 0, message = "所属组织ID不能小于0")
    private Integer frame;

    @ApiModelProperty(value = "供应商ID", required = true, example = "1")
    @NotNull(message = "供应商ID不能为空")
    @Min(value = 1, message = "供应商ID必须大于0（需存在有效的供应商）") // 供应商必须存在，ID至少为1
    private Integer supplier;

    @ApiModelProperty(value = "单据时间（时间戳，由LocalDateTime转换而来）", required = true, example = "1761187200")
    @NotNull(message = "单据时间戳不能为空")
    @Min(value = 0, message = "单据时间戳不能小于0（需为有效时间）") // 时间戳非负
    private Integer time;

    @ApiModelProperty(value = "单据编号", required = true, example = "CGD2510231529348")
    @NotBlank(message = "单据编号不能为空") // 编号需有实际内容，不能为null或空白
    private String number;

    @ApiModelProperty(value = "单据金额", required = true, example = "2.0000")
    @NotNull(message = "单据金额不能为空")
    @DecimalMin(value = "0", inclusive = true, message = "单据金额不能小于0") // 金额非负
    private BigDecimal total;

    @ApiModelProperty(value = "实际金额", required = true, example = "2.0000")
    @NotNull(message = "实际金额不能为空")
    @DecimalMin(value = "0", inclusive = true, message = "实际金额不能小于0")
    private BigDecimal actual;

    @ApiModelProperty(value = "实付金额", required = true, example = "2.0000")
    @NotNull(message = "实付金额不能为空")
    @DecimalMin(value = "0", inclusive = true, message = "实付金额不能小于0")
    private BigDecimal money;

    @ApiModelProperty(value = "单据费用", required = true, example = "0.0000")
    @NotNull(message = "单据费用不能为空")
    @DecimalMin(value = "0", inclusive = true, message = "单据费用不能小于0")
    private BigDecimal cost;

    @ApiModelProperty(value = "结算账户ID",required = true, example = "1")
    @Min(value = 0, message = "结算账户ID不能小于0（若填写需为有效账户）") // 可选字段，填写时需非负
    private Integer account;

    @ApiModelProperty(value = "关联人员ID", required = true,example = "1")
    @Min(value = 0, message = "关联人员ID不能小于0（若填写需为有效人员）")
    private Integer people;

    @ApiModelProperty(value = "备注信息", required = false ,example = "传入是的采购备注")// 备注可选，允许null或空白，无需强制校验
    private String data;

    @ApiModelProperty(value = "审核状态[0:未审核|1:已审核]", required = true, example = "0")
    @NotNull(message = "审核状态不能为空")
    @Min(value = 0, message = "审核状态只能是0（未审核）或1（已审核）")
    @Max(value = 1, message = "审核状态只能是0（未审核）或1（已审核）")
    private Integer examine;

    @ApiModelProperty(value = "核对状态[0:未核对|1:已核对]", required = true, example = "0")
    @NotNull(message = "核对状态不能为空")
    @Min(value = 0, message = "核对状态只能是0（未核对）或1（已核对）")
    @Max(value = 1, message = "核对状态只能是0（未核对）或1（已核对）")
    private Integer check;

    @ApiModelProperty(value = "物流信息（JSON字符串）", required = false, example = "sf12345")
    // 物流信息可选，允许null或特定格式，暂不做格式校验（可根据实际JSON规则添加@Pattern）
    private String logistics;

    @ApiModelProperty(value = "扩展信息（JSON字符串）", required = false, example = "{}")
    // 扩展信息可选，同上
    private String more;

    @ApiModelProperty(value = "单据附件", required = false , example = "http://localhost:8080/file.word")
    private String file;

    @ApiModelProperty(value = "核销状态[0:未核销|1:部分核销|2:已核销]", required = false, example = "0")
    @Min(value = 0, message = "核销状态只能是0、1、2")
    @Max(value = 2, message = "核销状态只能是0、1、2")
    private Integer nucleus;

    @ApiModelProperty(value = "费用状态[0:未结算|1:部分结算|2:已结算|3:无需结算]", required = false, example = "0")
    @Min(value = 0, message = "费用状态只能是0、1、2、3")
    @Max(value = 3, message = "费用状态只能是0、1、2、3")
    private Integer cse;

    @ApiModelProperty(value = "发票状态[0:未开票|1:部分开票|2:已开票|3:无需开具]", required = false, example = "0")
    @Min(value = 0, message = "发票状态只能是0、1、2、3")
    @Max(value = 3, message = "发票状态只能是0、1、2、3")
    private Integer invoice;

    @ApiModelProperty(value = "制单人", required = true, example = "0")
    @NotNull(message = "制单人ID不能为空")
    @Min(value = 1, message = "制单人ID必须大于0（需为有效用户）") // 制单人需存在，ID至少为1
    private Integer user;
}