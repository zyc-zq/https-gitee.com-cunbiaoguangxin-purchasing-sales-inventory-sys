package com.zeroone.star.project.query.j1.sysconfig;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiParam;
import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * <p>
 * 描述：字典类型名称查询数据对象
 * </p>
 */
@Data
@ApiModel("字典名称查询对象")
public class DictNameQuery {
    @NotBlank
    @ApiParam(value = "字典类型唯一标识", required = true, example = "f42afd7d846248528fe72d62c01e9d1e")
    String typeId;
}
