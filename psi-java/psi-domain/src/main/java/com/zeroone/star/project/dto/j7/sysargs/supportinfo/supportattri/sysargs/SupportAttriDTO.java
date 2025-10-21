package com.zeroone.star.project.dto.j7.sysargs.supportinfo.supportattri.sysargs;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 来自ailudick的说明
 *
 * @author ailudick
 * @data 2025/10/21
 */


@Data
@ApiModel("辅助属性参数")
public class SupportAttriDTO {
    @ApiModelProperty(name="id",example="1")
    private  String id;
    @ApiModelProperty(name="属性",example="颜色")
    private  String name;
    @ApiModelProperty(name="属性排序",example="1")
    private  Integer sort;
    @ApiModelProperty(name="备注属性",example="服饰颜色")
    private  String data;
}
