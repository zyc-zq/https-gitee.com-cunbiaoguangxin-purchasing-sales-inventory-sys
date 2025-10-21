package com.zeroone.star.project.dto.j7.sysargs.supportinfo.supportattri;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * 来自昭熙的说明
 *
 * @author 昭熙
 * @data 2025/10/21
 */
@ApiModel("修改辅助属性")
public class UpdateAttributeDTO {
    /** 属性ID（必填，指定修改哪条数据） */
    @ApiModelProperty(("属性ID"))
    @NotBlank(message = "属性ID不能为空")
    private String id;
    /** 属性名称（必填） */
    @ApiModelProperty("属性名称")
    @NotBlank(message = "属性名称不能为空")
    private String name;
    /** 属性排序（必填，正整数） */
    @ApiModelProperty("属性排序")
    @NotNull(message = "属性排序不能为空")
    private Integer sort;
    /** 备注信息（可选） */
    private String data;

}
