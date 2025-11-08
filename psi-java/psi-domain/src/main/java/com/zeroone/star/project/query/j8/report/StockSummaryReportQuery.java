package com.zeroone.star.project.query.j8.report;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
@ApiModel("商品查询参数")
public class StockSummaryReportQuery {
//    @ApiModelProperty(value = "goods关联查询用，前端不传参", example = "1")
//    private int id;

    @ApiModelProperty(value = "商品名称",example = "华为Mate60")
    private String goods;

    @ApiModelProperty(value ="仓库信息",example = "北京主仓库")
    private String warehouse;

//    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @ApiModelProperty(value = "查询范围时间-早", example = "2020-10-21")
    private LocalDate startTime;

//    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @ApiModelProperty(value = "查询范围时间-晚", example = "2025-10-22")
    private LocalDate endTime;

    @ApiModelProperty(value = "分页查询第几页", example = "1")
    private int page;

    @ApiModelProperty(value = "一页展示的数据量", example = "30")
    private int limit;
}
