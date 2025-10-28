package com.zeroone.star.storemanagement.entity;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class EntryInfoDO {
    //TODO: @ExcelProperty(value = "规格属性", index = 1) 在goods表中

    private String id;

    private String pid;

    @ExcelProperty(value = "商品名称", index = 0)
    private String goods;

    @ExcelProperty(value = "辅助属性", index = 2)
    private String attr;

    @ExcelProperty(value = "单位", index = 3)
    private String unit;

    @ExcelProperty(value = "仓库", index = 4)
    private String warehouse;

    @ExcelProperty(value = "批次号", index = 5)
    private String batch;

    private LocalDate mfd;

    @ExcelProperty(value = "成本", index = 6)
    private BigDecimal price;

    @ExcelProperty(value = "数量", index = 7)
    private BigDecimal nums;

    @ExcelProperty(value = "序列号", index = 8)
    private String serial;

    @ExcelProperty(value = "总成本", index = 9)
    private BigDecimal total;

    @ExcelProperty(value = "备注信息", index = 10)
    private String data;
}
