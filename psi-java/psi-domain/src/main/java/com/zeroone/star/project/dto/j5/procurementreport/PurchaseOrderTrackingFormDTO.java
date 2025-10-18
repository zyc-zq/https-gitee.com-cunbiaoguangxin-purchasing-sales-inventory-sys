package com.zeroone.star.project.dto.j5.procurementreport;

import com.zeroone.star.project.query.PageQuery;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 采购订单跟踪表对象
 * @author yu
 * @date 2025/10/18
 */
@Data
@ApiModel("采购订单跟踪表数据对象")
public class PurchaseOrderTrackingFormDTO {

    @ApiModelProperty(value = "所属组织", example = "0")
    private String frame;
}
