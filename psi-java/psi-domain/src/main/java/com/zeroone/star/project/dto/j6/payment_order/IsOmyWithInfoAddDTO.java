package com.zeroone.star.project.dto.j6.payment_order;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.math.BigDecimal;
@Data
@ApiModel("主表和信息表新增DTO")
public class IsOmyWithInfoAddDTO {
    @NotBlank(message="供应商不能为空")
    @ApiModelProperty(value = "供应商",example = "中创集团")
    private Integer supplier;

    @NotBlank(message="单据日期不能为空")
    @ApiModelProperty(value = "单据日期",example = "2025-10-22")
    private Integer time;

    @NotBlank(message="单据编号不能为空")
    @ApiModelProperty(value = "单据编号",example = "FKD2510212026264")
    private String number;

    @NotBlank(message="单据金额不能为空")
    @ApiModelProperty(value = "单据金额",example = "100")
    private BigDecimal total;

    @ApiModelProperty(value = "关联人员",example = "张三")
    private Integer people;

    @ApiModelProperty(value = "单据附件",example = "点击上传")
    private String file;

    @ApiModelProperty(value = "备注信息")
    private String data;

    @ApiModelProperty(value = "结算账户",example = "中创资金")
    private Integer account;

    @NotBlank(message="结算金额不能为空")
    @ApiModelProperty(value = "结算金额",example = "1000")
    private BigDecimal money;

    @NotBlank(message="结算号不能为空")
    @ApiModelProperty(value = "结算号",example = "9682014111")
    private String settle;

    @NotBlank(message="备注信息不能为空")
    @ApiModelProperty(value = "备注信息")
    private String data1;
}
