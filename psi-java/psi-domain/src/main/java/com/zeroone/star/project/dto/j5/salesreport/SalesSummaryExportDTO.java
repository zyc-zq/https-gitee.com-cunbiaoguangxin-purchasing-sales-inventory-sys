package com.zeroone.star.project.dto.j5.salesreport;


import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * <p>
 * 描述：仅包含Excel需要的扁平化字段
 */
@Data
public class SalesSummaryExportDTO {
    @ExcelProperty("商品名称")
    private String productName;

    @ExcelProperty("属性")
    private String attribute;

    @ExcelProperty("仓库")
    private String warehouse;

    @ExcelProperty("单位")
    private String unit;

    @ExcelProperty("销售单价")
    private BigDecimal SalesPrice;

    @ExcelProperty("销售数量")
    private Integer salesQuantity;

    @ExcelProperty("销售金额")
    private BigDecimal salesAmount;

    @ExcelProperty("退货单价")
    private BigDecimal returnPrice;

    @ExcelProperty("退货数量")
    private Integer returnQuantity;

    @ExcelProperty("退货金额")
    private BigDecimal returnAmount;

    @ExcelProperty("总数量")
    private Integer totalQuantity;

    @ExcelProperty("总金额")
    private BigDecimal totalAmount;
}
