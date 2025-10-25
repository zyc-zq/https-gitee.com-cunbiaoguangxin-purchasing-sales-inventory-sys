package com.zeroone.star.project.dto.j7.money.transfer;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

/**
 * 类名：AddAllotDTO
 * 包名：com.zeroone.star.project.dto.j7.money.transfer
 * 描述：新增转账单
 * 作者：hh
 * 创建日期：2025/10/18
 * 版本号：V1.0
 */
@Data
@ApiModel("新增转账单数据对象")
public class AddAllotDTO {
    @NotNull(message = "id不为空")
    @ApiModelProperty(value = "转账单id",example = "1", required = true)
    private String id;
    @ApiModelProperty(value = "转出账户",example = "转出账户id",required = true)
    private String  account;
    @ApiModelProperty(value = "转入账户",example = "转入账户id",required = true)
    private String tat;
    @ApiModelProperty(value = "结算金额",example = "200",required = true)
    @NotNull(message = "金额不能为空")  // 非空校验
    @DecimalMin(value ="0.01", message = "金额必须大于 0")  // 数值范围校验
    private BigDecimal money;
    @ApiModelProperty(value = "结算号",example = "Jssssxxx",required = true)
    private  String settle;
    @ApiModelProperty(value = "备注信息",example = "测试转账")
    private String data;
}
