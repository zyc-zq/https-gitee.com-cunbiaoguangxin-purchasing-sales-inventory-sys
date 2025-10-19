package com.zeroone.star.project.query.j5.fundreport;

import com.zeroone.star.project.query.PageQuery;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 应收账款明细表查询类
 */
@Data
@ApiModel("应收账款明细表查询参数")
public class DetailedListOfAccountsReceivableQuery extends PageQuery {

    @ApiModelProperty(value = "客户", example = "")
    private String customer;

    @ApiModelProperty(value = "客户类型", example = "全部用户")
    private String type;

    @ApiModelProperty(value = "开始时间", example = "")
    private String startTime;

    @ApiModelProperty(value = "结束时间", example = "")
    private String endTime;
}
