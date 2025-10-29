package com.zeroone.star.project.dto.j8.finance.tradeinvoice;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDateTime;
@Data
public class TradeInvoiceDTO {

    @ApiModelProperty(value = "单据类型", example = "0")
    private String type;
    @ApiModelProperty(value = "所属单据", example = "0")
    @JsonProperty("class")
    private String clazz;

    @ApiModelProperty(value = "开票时间", example = "2025-10-20 15:23:00")
    private LocalDateTime time;
    @ApiModelProperty(value = "发票号码", example = "QTZCD2510201810404")
    private String number;
    @ApiModelProperty(value = "发票标题", example = "1")
    private String title;
    @ApiModelProperty(value = "开票金额", example = "1")
    private String total;
    @ApiModelProperty(value = "发票附件", example = "1")
    private String file;
    @ApiModelProperty(value = "备注信息", example = "1")
    private String data;


}
