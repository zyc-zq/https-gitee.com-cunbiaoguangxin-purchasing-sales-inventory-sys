package com.zeroone.star.project.dto.j4.sale;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ApiModel("销售退货单数据对象")
public class SaleReturnDTO {
    @ApiModelProperty(value = "销售退货单id", example = "1")
    private String id;

    @ApiModelProperty(value = "关联单据", example = "SELL001")
    private String source;

    @ApiModelProperty(value = "所属组织", example = "01星球")
    private String frame;

    @ApiModelProperty(value = "客户", example = "张三")
    private String customer;

    @ApiModelProperty(value = "单据时间", example = "2020-01-02")
    private LocalDateTime time;

    @ApiModelProperty(value = "单据编号", example = "XSTH202301020001")
    private String number;

    @ApiModelProperty(value = "单据金额", example = "1000.00")
    private BigDecimal total;

    @ApiModelProperty(value = "实际金额", example = "1000.00")
    private BigDecimal actual;

    @ApiModelProperty(value = "实付金额", example = "1000.00")
    private BigDecimal money;

    @ApiModelProperty(value = "单据费用", example = "0.00")
    private BigDecimal cost;

    @ApiModelProperty(value = "结算账户", example = "现金账户")
    private String account;

    @ApiModelProperty(value = "关联人员", example = "李四")
    private String people;

    @ApiModelProperty(value = "物流信息", example = "顺丰快递")
    private String logistics;

    @ApiModelProperty(value = "备注信息", example = "质量问题退货")
    private String data;

}

