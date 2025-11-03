package com.zeroone.star.purchase.excel;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.zeroone.star.purchase.excel.converter.LocalDateToStringConverter;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@ExcelIgnoreUnannotated
public class BuyInfoDetailExcel {

    @ExcelProperty("商品名称")
    private String goods;

    @ExcelProperty("规格型号")
    private String spec;

    @ExcelProperty("辅助属性")
    private String additionalAttr;

    @ExcelProperty("单位")
    private String unit;

    @ExcelProperty("仓库")
    private String warehouse;

/*    @ExcelProperty("批次号")
    private String batch;*/

/*    @ExcelProperty(value = "生产日期", converter = LocalDateToStringConverter.class)
    private LocalDateTime produceDate;*/

    @ExcelProperty("单价")
    private BigDecimal price;

    @ExcelProperty("数量")
    private BigDecimal quantity;

//    @ExcelProperty("序列号")
    private String serialNo;

    @ExcelProperty("折扣率(%)")
    private BigDecimal discountRate;

    @ExcelProperty("折扣额")
    private BigDecimal discountAmount;

    @ExcelProperty("金额")
    private BigDecimal amount;

//    @ExcelProperty("税率(%)")
    private BigDecimal taxRate;

//    @ExcelProperty("税额")
    private BigDecimal taxAmount;

//    @ExcelProperty("价税合计")
    private BigDecimal totalWithTax;

    @ExcelProperty("备注信息")
    private String remark;

    // 以下为不导出的属性，无Excel注解
    private String id;
    // 所属采购单
    private String pid;
    // 关联详情bor
    private String source;
    // 退货数量
    private BigDecimal retreat;
}
