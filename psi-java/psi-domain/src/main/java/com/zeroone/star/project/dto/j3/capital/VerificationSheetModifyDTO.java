package com.zeroone.star.project.dto.j3.capital;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class VerificationSheetModifyDTO extends VerificationSheetAddDTO{

    @ApiModelProperty(value = "核销单id")
    private String id;
}
