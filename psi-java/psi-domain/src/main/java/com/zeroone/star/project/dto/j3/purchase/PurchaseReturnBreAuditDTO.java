package com.zeroone.star.project.dto.j3.purchase;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import java.util.List;

/**
 * @Author: 斗气化码
 * @CreateTime: 2025-10-23
 * @Description: 采购退货单审核/反审核DTO
 * @Version: 1.0
 */
@Data
@ApiModel("采购退货单审核DTO")
public class PurchaseReturnBreAuditDTO {
    @ApiModelProperty(value = "采购退货ID列表", required = true, example = "[\"1\", \"2\", \"3\"]")
    @NotEmpty(message = "采购退货单ID列表不能为空")
    private List<String> ids;

    @ApiModelProperty(value = "审核意见", example = "审核通过")
    private String remark;
}
