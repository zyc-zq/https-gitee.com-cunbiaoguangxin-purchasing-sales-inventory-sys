package com.zeroone.star.project.query.j3.capital;

import cn.hutool.core.date.DateTime;
import com.zeroone.star.project.query.PageQuery;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDate;

/**
 * <p>
 * 核销单查询参数
 * </p>
 *
 * @author 简单点
 * @since 2025-10-19
 */
@Data
@ApiModel("核销单查询参数")
public class WrittenOffQuery extends PageQuery {

    @ApiModelProperty(value = "客户名称",example = "张三")
    private String customer;

    @ApiModelProperty(value = "供应商名称",example = "李四")
    private String supplier;

    @ApiModelProperty(value = "核销单编号",example = "SKD2509231616598")
    private String number;

    @ApiModelProperty(value = "核销单类型",example = "1")
    private Integer type;

    @ApiModelProperty(value = "核销单开始日期",example = "2025-10-19")
    private LocalDate startTime;

    @ApiModelProperty(value = "核销单截至日期",example = "2025-10-19")
    private LocalDate endTime;

    @ApiModelProperty(value = "核销单制单人",example = "王五")
    private String creator;

    @ApiModelProperty(value = "关联人员",example = "陈六")
    private String people;

    @ApiModelProperty(value = "核销单审核状态",example = "1")
    private Integer status;

    @ApiModelProperty(value = "核销单备注信息",example = "无")
    private String data;
}
