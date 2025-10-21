package com.zeroone.star.project.dto.j6.basic_information.fund_account;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import java.math.BigDecimal;
import java.util.Date;

/**
 * <p>
 * 描述: 资金账户（新增、修改）
 * </p>
 *
 * @author goldenHour
 * @version 1.0.0
 */
@Data
@ApiModel(description = "资金账户（新增、修改）")
public class SaveAccountDTO {

    @ApiModelProperty(value = "资金账户ID",required = true)
    @NotEmpty(message = "资金账户ID不能为空")
    private String id;

    @ApiModelProperty("资金账户名称")
    private String name;

    @ApiModelProperty("资金账户编号")
    private String number;

    @ApiModelProperty("所属组织")
    private String frame;

    @ApiModelProperty("余额日期")
    private Date time;

    @ApiModelProperty("期初余额")
    private BigDecimal initial;

    @ApiModelProperty("余额")
    private BigDecimal balance;

    @ApiModelProperty("备注信息")
    private String data;

}
