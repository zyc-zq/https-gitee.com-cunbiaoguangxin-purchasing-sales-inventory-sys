package com.zeroone.star.project.dto.j6.payment_order;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 付款单详情导入DTO（接收Excel导入数据）
 */
@Data
public class OmyInfoImportDTO {
    @ExcelProperty(value = "详情ID", index = 0)
    private String id;

    @ExcelProperty(value = "所属付款单ID", index = 1)
    private String pid;

    @ExcelProperty(value = "结算账户", index = 2)
    private String account;

    @ExcelProperty(value = "结算金额", index = 3)
    private BigDecimal money;

    @ExcelProperty(value = "结算号", index = 4)
    private String settle;

    @ExcelProperty(value = "备注信息", index = 5)
    private String data;
}
