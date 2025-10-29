package com.zeroone.star.project.dto.j8.report;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
/*
* autor:fy
* */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ApiModel("仓库")
public class WarehouseDTO {
    @ApiModelProperty(value = "仓库编号", example = "1")
    private Integer warehouseNo; // 1:1号仓库 2:2号仓库

    @ApiModelProperty(value = "仓库名称", example = "1号仓库")
    private String warehouseName;


    @ApiModelProperty(value = "仓库成本", example = "10")
    private BigDecimal cost;

    @ApiModelProperty(value = "仓库数量", example = "300")
    private BigDecimal quantity;

    @ApiModelProperty(value = "仓库总成本", example = "3000")
    private BigDecimal talCost;
}
