package com.zeroone.star.project.vo.j6.payment_order;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

@Data
public class PaymentOrderExportVO {
    @ExcelProperty("付款单号")
    private String orderNo;

    @ExcelProperty("供应商名称")
    private String supplierName;

    @ExcelProperty("付款金额")
    private String amount;

    @ExcelProperty("付款时间")
    private String payTime;


}
