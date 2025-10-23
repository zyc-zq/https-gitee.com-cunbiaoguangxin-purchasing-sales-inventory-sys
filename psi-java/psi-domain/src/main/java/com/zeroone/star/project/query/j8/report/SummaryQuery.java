package com.zeroone.star.project.query.j8.report;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@ApiModel(description = "收发明细报表查询参数")
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SummaryQuery {
    @ApiModelProperty(value = "单据类型", example = "采购订单", required = false)
    private String type;          // 单据类型

    @ApiModelProperty(value = "开始时间", example = "2023-01-01T00:00:00", required = false)
    private LocalDateTime startTime; // 开始时间

    @ApiModelProperty(value = "结束时间", example = "2023-12-31T23:59:59", required = false)
    private LocalDateTime endTime;   // 结束时间

    @ApiModelProperty(value = "商品", example = "iPhone 15", required = false)
    private String goods;         // 商品

    @ApiModelProperty(value = "仓库", example = "北京仓", required = false)
    private String warehouse;     // 仓库

    @ApiModelProperty(value = "当前页码", example = "1", required = false)
    private final Integer pageNum = 1;  // 当前页码，默认第一页

    @ApiModelProperty(value = "每页大小", example = "10", required = false)
    private final Integer pageSize = 10;// 每页大小，默认10条
}
