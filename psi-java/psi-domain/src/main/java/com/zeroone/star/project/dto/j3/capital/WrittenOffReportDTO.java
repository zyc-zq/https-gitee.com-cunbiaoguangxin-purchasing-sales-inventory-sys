package com.zeroone.star.project.dto.j3.capital;

import cn.hutool.core.date.DateTime;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * <p>
 * 核销单DTO
 * </p>
 *
 * @author 简单点
 * @since 2025-10-19
 */
@Data
@ApiModel("核销单报表DTO")
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class WrittenOffReportDTO {
    @ApiModelProperty(value = "所属组织",example = "暂无")
    private String frame;

    @ApiModelProperty(value = "客户名称",example = "张三")
    private String customer;

    @ApiModelProperty(value = "供应商名称",example = "李四")
    private String supplier;

    @ApiModelProperty(value = "核销单编号",example = "SKD2509231616598")
    private String number;

    @ApiModelProperty(value = "核销单类型",example = "1")
    private Integer type;

    @ApiModelProperty(value = "单据时间",example = "2025-10-19")
    private LocalDate time;

    @ApiModelProperty(value = "核销金额",example = "1000.00")
    private BigDecimal money;

    @ApiModelProperty(value = "关联人员",example = "王五")
    private String people;

    @ApiModelProperty(value = "审核状态",example = "1")
    private Integer status;

    @ApiModelProperty(value = "制单人",example = "王五")
    private String creator;

    @ApiModelProperty(value = "备注信息",example = "暂无")
    private String data;

    @ApiModelProperty(value = "相关操作",example = "陈六")
    private String operation;
}
