package com.zeroone.star.project.dto.j7.sysargs.supportinfo.supportattri;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;


@ApiModel("新增辅助参数")
public class AddAttributeDTO {
    /** 属性名称必须填写 */
    @ApiModelProperty("属性名称")
    @NotBlank(message = "属性名称不能为空")
    private String name;
    /** 属性排序必须填写 */
    @NotNull(message = "属性排序不能为空")
    @ApiModelProperty("属性排序")
    private Integer sort;
    /** 备注信息可以不填 */
    @ApiModelProperty("备注信息")
    private String data;
}
