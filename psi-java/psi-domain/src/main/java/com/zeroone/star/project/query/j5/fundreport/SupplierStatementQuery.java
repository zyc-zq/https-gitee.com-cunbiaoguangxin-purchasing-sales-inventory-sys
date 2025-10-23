package com.zeroone.star.project.query.j5.fundreport;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@ApiModel("查询供应商对账表参数")
public class SupplierStatementQuery {

    @ApiModelProperty(value = "供应商名",example = "建材王总")
    private String name;

    @ApiModelProperty(value = "隐藏/显示明细")
    private boolean hideOrShowDetail;

    @ApiModelProperty(value = "开始时间",example = "2000-10-1")
    private LocalDateTime beginTime;

    @ApiModelProperty(value = "结束时间",example = "2000-10-1")
    private LocalDateTime endTime;
}
