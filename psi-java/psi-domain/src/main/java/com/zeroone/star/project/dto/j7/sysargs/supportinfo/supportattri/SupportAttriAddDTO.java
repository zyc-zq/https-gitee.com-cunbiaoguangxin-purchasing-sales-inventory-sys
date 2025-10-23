package com.zeroone.star.project.dto.j7.sysargs.supportinfo.supportattri;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 添加辅助属性数据对象
 *
 * @author ailudick
 * @data 2025/10/21
 */
@Data
@ApiModel("添加辅助属性参数")
public class SupportAttriAddDTO {

    @ApiModelProperty(value = "属性id",example = "2")
    private String id;
    @ApiModelProperty(value="属性",example="颜色")
    private  String name;
    @ApiModelProperty(value="属性排序",example="1")
    private  Integer sort;
    @ApiModelProperty(value="备注属性",example="服饰颜色")
    private  String data;
}
