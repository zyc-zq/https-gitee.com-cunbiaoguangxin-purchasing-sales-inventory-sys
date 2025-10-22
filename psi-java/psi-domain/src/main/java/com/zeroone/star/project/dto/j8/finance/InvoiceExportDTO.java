package com.zeroone.star.project.dto.j8.finance;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Api("购销发票的详情的对象")
public class InvoiceExportDTO {

    @ApiModelProperty("单据类型")
    private String type;

    @ApiModelProperty("所属单据")
    private String className;

    @ApiModelProperty("开票时间")
    private LocalDateTime time;

    @ApiModelProperty("发票号码")
    private String number;

    @ApiModelProperty("发票抬头")
    private String title;

    @ApiModelProperty("开票金额")
    private BigDecimal money;

    @ApiModelProperty("发票附件")
    private String file;

    @ApiModelProperty("备注信息")
    private String data;
}
