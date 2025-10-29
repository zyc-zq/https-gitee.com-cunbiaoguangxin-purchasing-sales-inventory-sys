package com.zeroone.star.project.dto.j8.finance.tradeexpense;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.apache.poi.hpsf.Decimal;

import java.time.LocalDateTime;

@Data
@ApiModel(value = "TradeExpenseReportDTO", description = "购销费用报表查询响应DTO")
public class TradeExpenseReportDTO {
    @ApiModelProperty(value = "关联单据",example = "10")
    private String source;  //在sell表
    @ApiModelProperty(value = "所属组织") //需联表查询
    private String organization;
    @ApiModelProperty(value = "往来单位") //需联表查询
    private String partnerUnit;
    @ApiModelProperty(value = "单据时间",example = "2024-10-22")
    private LocalDateTime time;
    @ApiModelProperty(value = "单据编号",example = "XSD2506131730194\n")
    private String number;
    @ApiModelProperty(value = "支出类别（如：运输费、包装费、差旅费等）")
    private String expenseType;  //需联表查询
    @ApiModelProperty(value = "结算状态",example = "0")
    private Integer ces;  //在sell表
    @ApiModelProperty(value = "金额",example = "10")
    private Decimal total;  //在sell表
}
