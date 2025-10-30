package com.zeroone.star.project.query.j8.report;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@ApiModel("商品查询参数")
public class StockSummaryReportQuery {

    @ApiModelProperty(value = "商品名称",example = "刀具")
    private String goodsName;

    @ApiModelProperty(value ="仓库信息",example = "1号仓库")
    private String warehouseName;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "查询范围时间-早", example = "2025-10-21 10:00:00")
    private LocalDateTime startTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "查询范围时间-晚", example = "2025-10-21 15:00:00")
    private LocalDateTime endTime;
}
