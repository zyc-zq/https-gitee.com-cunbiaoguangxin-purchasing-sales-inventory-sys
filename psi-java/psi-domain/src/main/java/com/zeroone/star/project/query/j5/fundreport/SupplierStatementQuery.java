package com.zeroone.star.project.query.j5.fundreport;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@ApiModel("查询供应商对账表参数")
public class SupplierStatementQuery {

    @ApiModelProperty(value = "供应商名",example = "建材王总")
    private String name;

    @ApiModelProperty(value = "隐藏/显示明细")
    private boolean hideOrShowDetail;

    @DateTimeFormat(pattern = "yyyy-M-d")
    @ApiModelProperty(value = "开始时间",example = "2023-10-10")
    private LocalDate beginTime;

    @DateTimeFormat(pattern = "yyyy-M-d")
    @ApiModelProperty(value = "结束时间",example = "2025-10-10")
    private LocalDate endTime;

    @ApiModelProperty(value = "页码",example = "1")
    private Integer pageNum;

    @ApiModelProperty(value = "每条页数",example = "100")
    private Integer pageSize;
}
