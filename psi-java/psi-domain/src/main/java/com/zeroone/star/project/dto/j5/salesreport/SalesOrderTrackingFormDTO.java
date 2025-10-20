package com.zeroone.star.project.dto.j5.salesreport;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 销售订单跟踪表对象类
 *
 * @author leyu
 * @date 2025-10-19
 */

@Data
@ApiModel("销售订单跟踪表数据对象")
public class SalesOrderTrackingFormDTO {

    @ApiModelProperty(value = "所属组织", example = "A公司")
    private String frame;
    @ApiModelProperty(value = "客户", example = "B公司")
    private String customer;
    @ApiModelProperty(value = "单据时间", example = "2025-10-19")
    private String time;
    @ApiModelProperty(value = "单据编号", example = "100001")
    private String number;
    @ApiModelProperty(value = "商品名称", example = "外套")
    private String goods;
    @ApiModelProperty(value = "辅助属性", example = "XL")
    private String attr;
    @ApiModelProperty(value = "仓库", example = "1号仓库")
    private String warehouse;
    @ApiModelProperty(value = "单位", example = "件")
    private String unit;
    @ApiModelProperty(value = "单价", example = "100")
    private double price;
    @ApiModelProperty(value = "数量", example = "100")
    private int nums;
    @ApiModelProperty(value = "金额", example = "10000.00")
    private BigDecimal total;
    @ApiModelProperty(value = "出库状态", example = "0",allowableValues = "0,1,2,3")
    private int state;
    @ApiModelProperty(value = "未出库数量", example = "2000")
    private int unstockedQuantity;
    @ApiModelProperty(value = "未出库金额", example = "2000.00")
    private BigDecimal unstockedAmount;
    @ApiModelProperty(value = "到货日期", example = "2025-10-31")
    private String arrival;
    @ApiModelProperty(value = "备注信息")
    private String data;
}
