package com.zeroone.star.project.dto.j3.capital;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import lombok.*;

import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * <p>
 * 待核销单DTO
 * </p>
 *
 * @author 简单点
 * @since 2025-10-19
 */
@Data
@SuppressWarnings("all")
@ApiModel("待核销单DTO")
@AllArgsConstructor
@NoArgsConstructor
public class VerificationSheetPendingBillOffDTO {
    //该类的字段对应数据库表 bill 和 buy

    @ApiModelProperty(value = "所属组织",example="暂无")
    private String frame;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @ApiModelProperty(value = "单据时间",example = "2025-10-19")
    private LocalDate time;

    @ApiModelProperty(value = "单据编号",example = "SKD2509231616598")
    private String number;

    //该字段对应数据库表 buy
    @Getter(AccessLevel.NONE)
    @Setter(AccessLevel.NONE)
    @ApiModelProperty(value = "核销类型",example = "0",notes = "核销状态[0:未核销|1:部分核销|2:已核销]")
    private String nucleus;

    //该字段对应数据库表 buy
    @ApiModelProperty(value = "单据金额",example = "1000.00")
    private BigDecimal total;


    public String getNucleus() {
        return nucleus;
    }

    public void setNucleus(String nucleus) {
        this.nucleus =convertNucleus(nucleus);
    }

    private String convertNucleus(String nucleus){
        if(nucleus==null){
            return "未知";
        }
        switch (nucleus){
            case "0":
                return "未核销";
            case "1":
                return "部分核销";
            case "2":
                return "已核销";
            default:
                return "未知";
        }
    }


}
