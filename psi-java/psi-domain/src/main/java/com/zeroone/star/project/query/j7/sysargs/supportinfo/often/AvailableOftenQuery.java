package com.zeroone.star.project.query.j7.sysargs.supportinfo.often;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
public class AvailableOftenQuery {
    @ApiModelProperty(value = "用户ID", example = "1001", required = true)
    @NotBlank(message = "用户ID不能为空")
    private String userId;
}