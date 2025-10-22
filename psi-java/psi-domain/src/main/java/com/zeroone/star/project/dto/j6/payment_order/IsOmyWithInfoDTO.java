package com.zeroone.star.project.dto.j6.payment_order;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel("主表和信息关联DTO")
public class IsOmyWithInfoDTO {
    @ApiModelProperty("主表信息")
    private IsOmyDTO omy;

    @ApiModelProperty("关联信息列表")
    private List<IsOmyInfoDTO> infoss;

    @ApiModelProperty("是否可以切换审核状态")
    public boolean getCanToggleExamine(){
        return omy != null && omy.getExamine() == 1;
    }


}
