package com.zeroone.star.purchase.excel;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

/**
 * 采购退货单导出简单报表Excel类
 *
 * @author 斗气化码
 * @since 2025-11-13
 */
@Data
public class PurchaseReturnExportExcel {

    @ExcelProperty(value = {"采购退货单列表", "所属组织"}, index = 0)
    private String frame;

    @ExcelProperty(value = {"采购退货单列表", "供应商"}, index = 1)
    private String supplier;

    @ExcelProperty(value = {"采购退货单列表", "单据时间"}, index = 2)
    private String time;

    @ExcelProperty(value = {"采购退货单列表", "单据编号"}, index = 3)
    private String number;

    @ExcelProperty(value = {"采购退货单列表", "单据金额"}, index = 4)
    private String total;

    @ExcelProperty(value = {"采购退货单列表", "实际金额"}, index = 5)
    private String actual;

    @ExcelProperty(value = {"采购退货单列表", "单据收款"}, index = 6)
    private String money;

    @ExcelProperty(value = {"采购退货单列表", "核销金额"}, index = 7)
    private String cancel;

    @ExcelProperty(value = {"采购退货单列表", "单据费用"}, index = 8)
    private String cost;

    @ExcelProperty(value = {"采购退货单列表", "关联人员"}, index = 9)
    private String people;

    @ExcelProperty(value = {"采购退货单列表", "审核状态"}, index = 10)
    private String examine;

    @ExcelProperty(value = {"采购退货单列表", "核销状态"}, index = 11)
    private String nucleus;

    @ExcelProperty(value = {"采购退货单列表", "费用状态"}, index = 12)
    private String cse;

    @ExcelProperty(value = {"采购退货单列表", "发票状态"}, index = 13)
    private String invoice;

    @ExcelProperty(value = {"采购退货单列表", "核对状态"}, index = 14)
    private String check;

    @ExcelProperty(value = {"采购退货单列表", "制单人"}, index = 15)
    private String user;

    @ExcelProperty(value = {"采购退货单列表", "备注信息"}, index = 16)
    private String data;

}
