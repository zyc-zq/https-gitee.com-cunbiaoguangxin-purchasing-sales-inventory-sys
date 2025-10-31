package com.zeroone.star.project.dto.j4.sale;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.OptBoolean;
import com.zeroone.star.project.dto.j4.sale.info.SalesReturnOrderInfo;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel("销售退货单数据对象")
public class SalesReturnOrderDTO {

    @ApiModelProperty(value = "销售退货单id",example = "1")
    private Integer id;
    @ApiModelProperty(value = "所属销售单id",example = "0")
    private Integer source;
    @ApiModelProperty(value = "客户id",example = "1")
    private Integer customer;
    // 指定可解析的格式（支持纯日期和带时间的格式）
    @JsonFormat(
            pattern = "yyyy-MM-dd",  // 支持纯日期格式
            shape = JsonFormat.Shape.STRING
    )
    @ApiModelProperty(value = "单据时间",example = "2020-01-01")
    private LocalDate time;
    @ApiModelProperty(value = "单据编号",example = "123456789")
    private String number;
    @ApiModelProperty(value = "单据金额",example = "5.0")
    private BigDecimal total;
    @ApiModelProperty(value = "实际金额",example = "5.0")
    private BigDecimal actual;
    @ApiModelProperty(value = "核对状态:0未核对，1已核对",example = "0")
    private Integer check;
    @ApiModelProperty(value = "审核状态:0未审核，1已审核",example = "0")
    private Integer examine;
    @ApiModelProperty(value = "备注",example = "无")
    private String data;
    @ApiModelProperty(value = "实付金额",example = "5.0")
    private BigDecimal money;
    @ApiModelProperty(value = "关联人员id",example = "1")
    private Integer people;
    @ApiModelProperty(value = "销售退货单详情数据对象",example = "")
    private SalesReturnOrderInfo[] salesReturnOrderInfos;
}
