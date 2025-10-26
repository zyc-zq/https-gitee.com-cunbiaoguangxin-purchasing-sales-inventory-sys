package com.zeroone.star.project.query.j7.money.transfer;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 类名：AllotDetailQuery
 * 包名：com.zeroone.star.project.query.j7.money.transfer
 * 描述：
 * 作者：hh
 * 创建日期：2025/10/18
 * 版本号：V1.0
 */
@Data
@ApiModel("获取指定转账单详情")
public class AllotDetailQuery {
    @ApiModelProperty(value = "单据日期",example = "2025-09-24",required = true)
    private LocalDate time;
    @ApiModelProperty(value = "单据编号",example = "0001",required = true)
    private String number;

}
