package com.zeroone.star.project.dto.j4.sale;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ApiModel("销售退货单生成数据对象")
public class SaleReturnGenerateDTO {

    @ApiModelProperty(value = "关联销售单", example = "sell_123456")
    private String source;

    @ApiModelProperty(value = "所属组织", example = "01星球")
    private String frame;

    @ApiModelProperty(value = "客户", example = "张三")
    private String customer;

    @ApiModelProperty(value = "单据时间", example = "2023-01-02 10:00:00")
    private LocalDateTime time;

    @ApiModelProperty(value = "单据编号", example = "XSTH202301020001")
    private String number;

    @ApiModelProperty(value = "结算账户", example = "现金账户")
    private String account;

    @ApiModelProperty(value = "关联人员", example = "李四")
    private String people;

    @ApiModelProperty(value = "物流信息", example = "顺丰快递")
    private String logistics;

    @ApiModelProperty(value = "商品明细JSON字符串", example = "[{'goods':'goods_001','price':5000.00}]")
    private String items;
}