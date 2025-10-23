package com.zeroone.star.project.query.j5.fundreport;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@ApiModel("查询客户对账表参数")
public class CustomerStatementQuery {

    @ApiModelProperty(value = "客户名",example = "王林")
    private String name;

    @ApiModelProperty(value = "隐藏/显示明细")
    private boolean hideOrShowDetail;

    @ApiModelProperty(value = "开始时间",example = "2000-10-1")
    private LocalDateTime beginTime;

    @ApiModelProperty(value = "结束时间",example = "2000-10-1")
    private LocalDateTime endTime;
}
