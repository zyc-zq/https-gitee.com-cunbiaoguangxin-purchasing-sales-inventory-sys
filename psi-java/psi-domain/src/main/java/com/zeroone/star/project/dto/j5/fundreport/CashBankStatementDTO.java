package com.zeroone.star.project.dto.j5.fundreport;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 现金银行报表对象
 */
@Data
@ApiModel("现金银行报表数据对象")
public class CashBankStatementDTO {

    @ApiModelProperty(value = "账户名称", example = "资金测试")
    private String name;

    @ApiModelProperty(value = "单据类型", example = "销售单")
    private String type;

    @ApiModelProperty(value = "所属组织", example = "默认组织")
    private String frame;

    @ApiModelProperty(value = "往来单位", example = "李虎")
    private String customer;

    @ApiModelProperty(value = "单据编号", example = "QTSRD250924171")
    private String number;

    @ApiModelProperty(value = "收入", example = "1000")
    private String income;

    @ApiModelProperty(value = "支出", example = "1000")
    private String expend;

    @ApiModelProperty(value = "账户余额", example = "1000")
    private String balance;

    @ApiModelProperty(value = "制单人", example = "")
    private String user;

    @ApiModelProperty(value = "备注", example = "")
    private String data;

}
