package com.zeroone.star.project.dto.j6.payment_order;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class PaymentOrderImportDTO {
    @ExcelProperty(value = "付款单号", index = 0) //
    private String orderNo;

    @ExcelProperty(value = "供应商名称", index = 1)
    private String supplierName;

    @ExcelProperty(value = "付款金额", index = 2)
    private BigDecimal amount;
}
