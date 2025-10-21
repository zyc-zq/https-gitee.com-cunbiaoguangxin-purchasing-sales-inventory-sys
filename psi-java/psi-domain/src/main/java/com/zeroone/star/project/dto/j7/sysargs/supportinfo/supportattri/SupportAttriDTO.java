package com.zeroone.star.project.dto.j7.sysargs.supportinfo.supportattri;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 类名：SupportAttriDTO
 * 包名：com.zeroone.star.project.dto.j7.sysargs.supportinfo.supportattri
 * 描述：
 * 作者：hh
 * 创建日期：2025/10/22
 * 版本号：V1.0
 */
@Data
@ApiModel("辅助属性列表数据")
public class SupportAttriDTO {
    @ApiModelProperty(name = "ID", example = "1")
    private String id;
    @ApiModelProperty(name = "属性", example = "颜色")
    private String name;
    @ApiModelProperty(name = "属性排序", example = "1")
    private String sort;
    @ApiModelProperty(name = "备注属性", example = "服饰颜色")
    private String data;
}
