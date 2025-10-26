package com.zeroone.star.project.dto.j3.capital;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
public class VerificationSheetModifyDTO extends VerificationSheetAddDTO{

    @ApiModelProperty(value = "核销单id")
    @NotBlank(message = "核销单id不能为空")
    private String id;
}
