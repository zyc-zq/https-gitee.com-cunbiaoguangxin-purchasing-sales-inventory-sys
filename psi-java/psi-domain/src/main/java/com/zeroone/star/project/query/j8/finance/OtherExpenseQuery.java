package com.zeroone.star.project.query.j8.finance;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.zeroone.star.project.query.PageQuery;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDate;

/**
 * 其他支出单查询数据对象
 */
@Data
@ApiModel("其它支出单查询参数")
public class OtherExpenseQuery extends PageQuery {
    @ApiModelProperty(value = "供应商", example = "中创集团")
    private String supplier;
    @ApiModelProperty(value = "单据编号", example = "QTZCD2510221417424")
    private String number;
    @ApiModelProperty(value = "开始日期", example = "2025-09-03")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate startDate;
    @ApiModelProperty(value = "结束日期", example = "2025-10-24")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate endDate;
    @ApiModelProperty(value = "资金账户", example = "四川账户")
    private String account;
    @ApiModelProperty(value = "关联人员", example = "张三")
    private String people;
    @ApiModelProperty(value = "制单人", example = "制单人001")
    private String user;
    @ApiModelProperty(value = "审核状态", example = "1")
    private int examine;
    @ApiModelProperty(value = "核销状态", example = "0")
    private int nucleus;
    @ApiModelProperty(value = "备注信息", example = "无")
    private String data;
}
