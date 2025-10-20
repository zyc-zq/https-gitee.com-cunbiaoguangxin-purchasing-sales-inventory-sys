package com.zeroone.star.project.query.j3.capital;

import cn.hutool.core.date.DateTime;
import com.zeroone.star.project.query.PageQuery;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDate;


/**
 * <p>
 * 待核销单查询参数
 * </p>
 *
 * @author 简单点
 * @since 2025-10-19
 */
@Data
@ApiModel("待核销单查询参数")
public class PendingWriteOffQuery extends PageQuery {
    @ApiModelProperty(value = "核销单编号",example = "SKD2509231616598")
    private String number;

    @ApiModelProperty(value = "核销单类型",example = "1")
    private Integer type;

    @ApiModelProperty(value = "核销单开始日期",example = "2025-10-19")
    private LocalDate startTime;

    @ApiModelProperty(value = "核销单截至日期",example = "2025-10-19")
    private LocalDate endTime;

    @ApiModelProperty(value = "核销单制单人",example = "张三")
    private String creator;

    @ApiModelProperty(value = "核销单备注信息",example = "无")
    private String data;
}
