package com.zeroone.star.project.dto.j3.capital;

import cn.hutool.core.date.DateTime;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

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
@ApiModel("核销单DTO")
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class WrittenOffDTO {
    @ApiModelProperty(value = "所属组织",example = "暂无")
    private String frame;

    @ApiModelProperty(value = "客户名称",example = "张三")
    private String customer;

    @ApiModelProperty(value = "供应商名称",example = "李四")
    private String supplier;

    @ApiModelProperty(value = "单据时间",example = "2025-10-19")
    private LocalDate time;

    @ApiModelProperty(value = "核销单编号",example = "SKD2509231616598")
    private String number;

    @ApiModelProperty(value = "核销单类型",example = "1")
    private Integer type;




}
