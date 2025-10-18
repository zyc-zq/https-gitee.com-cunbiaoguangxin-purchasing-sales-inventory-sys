package com.zeroone.star.project.query.j5.procurementreport;

import com.zeroone.star.project.query.PageQuery;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 采购订单跟踪表查询类
 * @author yu
 * @date 2025/10/18
 */
@Data
@ApiModel("采购订单跟踪表查询参数")
public class PurchaseOrderTrackingFormQuery extends PageQuery {


    @ApiModelProperty(value = "供应商", example = "工厂")
    private String supplier;


}
