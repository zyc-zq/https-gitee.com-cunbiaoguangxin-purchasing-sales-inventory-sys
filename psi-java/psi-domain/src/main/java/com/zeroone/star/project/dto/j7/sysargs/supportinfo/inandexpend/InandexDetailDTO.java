package com.zeroone.star.project.dto.j7.sysargs.supportinfo.inandexpend;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
@ApiModel("收支类别详情数据对象")
public class InandexDetailDTO {
    @ApiModelProperty(value = "类别id", example = "1")
    private Integer id;
    @ApiModelProperty(value = "类别名称", example = "销售收入")
    @NotBlank(message = "类别名称不能为空")
    private String name;
    @ApiModelProperty(value = "收支类型", example = "0")
    @NotBlank(message = "收支类型不能为空")
    private String type;
    @ApiModelProperty(value = "类别排序", example = "1")
    @NotBlank(message = "类别排序不能为空")
    private String sort;
    @ApiModelProperty(value = "备注信息", example = "提供服务所得收入")
    private String data;
}
