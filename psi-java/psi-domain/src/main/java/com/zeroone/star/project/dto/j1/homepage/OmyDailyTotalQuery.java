package com.zeroone.star.project.dto.j1.homepage;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiParam;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@ApiModel("首页-数据概览-付款单板块的统计时间范围")
public class OmyDailyTotalQuery {
    @ApiModelProperty(required = true, value = "指定从哪一天开始统计", example = "2025-10-10")
    LocalDate from;
    @ApiParam( required = true, value = "指定统计到哪一天", example = "2025-10-13")
    LocalDate to;
}
