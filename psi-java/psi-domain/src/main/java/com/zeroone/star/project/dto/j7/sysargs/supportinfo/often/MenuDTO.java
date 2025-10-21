package com.zeroone.star.project.dto.j7.sysargs.supportinfo.often;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 菜单列表数据对象
 */
@Data
@ApiModel("菜单列表数据对象")
public class MenuDTO {
    @ApiModelProperty(value = "菜单ID", example = "1")
    private Integer id;

    @ApiModelProperty(value = "父级菜单ID", example = "0")
    private Integer pid;

    @ApiModelProperty(value = "菜单名称", example = "系统参数")
    private String name;

    @ApiModelProperty(value = "菜单标识", example = "system")
    private String key;

    @ApiModelProperty(value = "资源路径", example = "/system/menu")
    private String resource;

    @ApiModelProperty(value = "图标", example = "el-icon-menu")
    private String ico;

    @ApiModelProperty(value = "所属分组", example = "admin")
    private String root;

    @ApiModelProperty(value = "额外描述", example = "系统设置组")
    private String data;
}