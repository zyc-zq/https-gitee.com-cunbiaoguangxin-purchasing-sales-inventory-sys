package com.zeroone.star.project.dto.j3.capital;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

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
public class VerificationSheetBillWrittenDTO {
    //该类的字段对应数据库表 bill 和 bill_info

    @ApiModelProperty(value = "所属组织",example = "暂无")
    private String frame;

    @ApiModelProperty(value = "客户",example = "张三")
    private String customer;

    @ApiModelProperty(value = "供应商",example = "李四")
    private String supplier;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @ApiModelProperty(value = "单据时间",example = "2025-10-19")
    private LocalDate time;

    @ApiModelProperty(value = "单据编号",example = "SKD2509231616598")
    private String number;

    //该字段对应数据库表 bill_info
    @ApiModelProperty(value = "核销类型",example = "预收冲应收")
    private String bill;




}
