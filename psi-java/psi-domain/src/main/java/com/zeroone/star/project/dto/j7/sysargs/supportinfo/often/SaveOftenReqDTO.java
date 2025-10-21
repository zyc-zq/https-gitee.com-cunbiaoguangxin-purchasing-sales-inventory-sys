package com.zeroone.star.project.dto.j7.sysargs.supportinfo.often;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * 保存用户常用功能的请求
 */
@Data
@ApiModel("保存用户常用功能的请求数据对象")
public class SaveOftenReqDTO {
    @ApiModelProperty(value = "用户ID", example = "1001", required = true)
    private Integer userId;

    @ApiModelProperty(value = "选中的菜单ID列表", example = "[1,2,3]", required = true)
    private List<Integer> menuIds;
}