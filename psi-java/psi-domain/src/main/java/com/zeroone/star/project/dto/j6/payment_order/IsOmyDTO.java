package com.zeroone.star.project.dto.j6.payment_order;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.math.BigDecimal;

@Data
@ApiModel("主表DTO")
public class IsOmyDTO {
    //这个是公共部分
    @ApiModelProperty("id")
    private Integer id;

    @NotBlank(message="供应商不能为空")
    @ApiModelProperty(value = "供应商",example = "中创集团")
    private Integer supplier;

    @NotBlank(message="单据日期不能为空")
    @ApiModelProperty(value = "单据日期",example = "2025-10-22")
    private Integer time;

    @NotBlank(message="单据编号不能为空")
    @ApiModelProperty(value = "单据编号",example = "FKD2506030235274")
    private String number;

    @NotBlank(message="单据金额不能为空")
    @ApiModelProperty(value = "单据金额",example = "1000")
    private BigDecimal total;

    @ApiModelProperty(value = "关联人员",example = "张三")
    private Integer people;

    @ApiModelProperty(value = "备注信息")
    private String data;
//-----------------------------------------------------------------------------
    //这个是获取主表列表拥有的特殊部分
    @NotBlank(message="所属组织不能为空")
    @ApiModelProperty(value = "所属组织，获取付款单列表操作时使用",example = "默认组织")
    private Integer frame;

    @NotBlank(message="审核不能为空")
    @ApiModelProperty(value = "审核状态，获取付款单列表操作时使用",example = "已审核")
    private int examine;

    @NotBlank(message="核销状态不能为空")
    @ApiModelProperty(value = "核销状态，获取付款单列表操作时使用",example = "未核销")
    private int nucleus;
//------------------------------------------------------------------------------
    @ApiModelProperty(value = "单据附件，获取付款单列表操作时不使用，其他情况使用")
    private String file;

    /*@ApiModelProperty(value = "扩展信息")
    private String more;*/



}
