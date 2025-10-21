package com.zeroone.star.project.dto.j7.sysargs.supportinfo.goodscategory;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
@ApiModel("商品类型传输对象")
public class CategoryDTO {

    @NotBlank(message = "类型编号不能为空")
    @ApiModelProperty(value = "商品类型id",example = "0")
    private Integer id;

    @NotBlank(message = "类型名称不能为空")
    @ApiModelProperty(value = "商品名称",example = "饮料酒水")
    private String name;

    private Integer sort;

    @NotBlank(message = "所属类别不能为空")
    @ApiModelProperty(value = "商品父类id",example = "0")
    private Integer pid;

    @NotBlank(message = "备注信息不能为空")
    private String data;

}
