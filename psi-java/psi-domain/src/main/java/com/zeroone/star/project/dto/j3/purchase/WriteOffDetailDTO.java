package com.zeroone.star.project.dto.j3.purchase;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@ApiModel("采购单核销详情")
public class WriteOffDetailDTO {
    @ApiModelProperty(value = "采购单核销id",example = "1")
    private String Id;

    @ApiModelProperty(value = "所属单据",example = "xxxxx")
    private String pid;

    @ApiModelProperty(value = "核销类型",example = "xxx")
    private String frame;

    @ApiModelProperty(value = "关联单据",example = "xxx公司")
    private String source;

    @ApiModelProperty(value = "单据时间",example = "2015-01-05")
    private LocalDateTime time;

    @ApiModelProperty(value = "核销金额",example = "1999.99")
    private BigDecimal money;


}
