package com.zeroone.star.storemanagement.entity;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class EntryDO {

        private Integer id;

        @ExcelProperty(value = "供应商", index = 1)
        private Integer supplier;

        @ExcelProperty(value = "所属组织", index = 0)
        private int frame;

        @ExcelProperty(value = "单据时间", index = 3)
        private LocalDateTime time;

        @ExcelProperty(value = "单据编号", index = 4)
        private String number;

        @ExcelProperty(value = "单据类型", index = 2)
        private Integer type;

        @ExcelProperty(value = "单据成本", index = 5)
        private BigDecimal total;

        @ExcelProperty(value = "单据费用", index = 6)
        private BigDecimal cost;

        @ExcelProperty(value = "关联人员", index = 7)
        private Integer people;

        private String logistics;

        private String file;

        @ExcelProperty(value = "备注信息", index = 12)
        private String data;

        private String more;

        @ExcelProperty(value = "审核状态", index = 8)
        private Integer examine;

        @ExcelProperty(value = "费用状态", index = 9)
        private Integer cse;

        @ExcelProperty(value = "核对状态", index = 10)
        private Integer check;

        @ExcelProperty(value = "制单人", index = 11)
        private Integer user;

}
