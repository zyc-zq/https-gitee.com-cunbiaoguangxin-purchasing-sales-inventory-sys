package com.zeroone.star.project.dto.j7.sysargs.supportinfo.inandexpend;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("添加收支类别数据对象")
public class InandexAddDTO extends InandexDTO {
    @ApiModelProperty(value = "收支类别id",example = "类别id",required = true)
    private Integer id;
    @ApiModelProperty(value = "类别名称", example = "销售收入" ,required = true)
    private String name;
    @ApiModelProperty(value = "收支类型", example = "0",required = true)
    private String type;
    @ApiModelProperty(value = "类别排序", example = "1",required = true)
    private String sort;
    @ApiModelProperty(value = "备注信息", example = "提供服务所得收入")
    private String data;
}
