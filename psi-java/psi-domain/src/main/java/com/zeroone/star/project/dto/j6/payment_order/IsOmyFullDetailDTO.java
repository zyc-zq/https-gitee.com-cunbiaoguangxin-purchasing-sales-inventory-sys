package com.zeroone.star.project.dto.j6.payment_order;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel("主表完整详情DTO")
public class IsOmyFullDetailDTO {
    @ApiModelProperty("主表信息")
    private IsOmyDTO omy;

    @ApiModelProperty("关联信息列表")
    private List<IsOmyInfoDTO> infos;

    @ApiModelProperty("关联账单列表")
    private List<IsOmyBillDTO> bills;
}
