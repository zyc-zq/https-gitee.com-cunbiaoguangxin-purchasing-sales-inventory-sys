package com.zeroone.star.project.vo.j1.homepage;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
@ApiModel(value = "BalanceVO", description = "返回资金数据")
public class BalanceSumVO {

    @ApiModelProperty(value = "总资产")
    private Double sumBalance;
    @ApiModelProperty(value = "资金余额")
    private Double customerBalance;
    @ApiModelProperty(value = "库存成本")
    private Double supplierBalance;
    @ApiModelProperty(value = "应收欠款")
    private Double accountBalance;
    @ApiModelProperty(value = "应付欠款")
    private Double goodBalance;
}
