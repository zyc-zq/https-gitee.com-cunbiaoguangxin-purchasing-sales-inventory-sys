package com.zeroone.star.project.dto.j1.sysconfig;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
@ApiModel("字典传输数据对象")
public class DictDTO /*继承addDTO*/{

    @ApiModelProperty(value = "编号", example = "1d7b0520e93e72715d5d6af1fb7d9a37")
    @NotBlank(message = "编号不能为空")
    String id;

}
