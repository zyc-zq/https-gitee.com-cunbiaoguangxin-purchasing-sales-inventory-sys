package com.zeroone.star.project.query.j5.fundreport;

import cn.hutool.core.date.DateTime;
import com.zeroone.star.project.query.PageQuery;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 现金银行报表查询类
 */
@Data
@ApiModel("现金银行报表查询参数")
public class CashBankStatementQuery extends PageQuery {

    @ApiModelProperty(value = "客户", example = "")
    private String customer;

    @ApiModelProperty(value = "供应商", example = "")
    private String supplier;

    @ApiModelProperty(value = "开始时间", example = "")
    private DateTime startTime;

    @ApiModelProperty(value = "结束时间", example = "")
    private DateTime endTime;

    @ApiModelProperty(value = "制单人", example = "")
    private String user;

    @ApiModelProperty(value = "资金账户", example = "")
    private String account;
}
