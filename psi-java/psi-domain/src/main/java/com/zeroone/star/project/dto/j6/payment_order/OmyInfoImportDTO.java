package com.zeroone.star.project.dto.j6.payment_order;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.math.BigDecimal;

/**
 * 付款单详情导入DTO（接收Excel导入数据）
 */
@Data
public class OmyInfoImportDTO {
    @NotBlank(message="详情ID不能为空")
    @ExcelProperty(value = "详情ID", index = 0)
    private String id;

    @NotBlank(message="所属付款单ID不能为空")
    @ExcelProperty(value = "所属付款单ID", index = 1)
    private String pid;

    @NotBlank(message="结算账户不能为空")
    @ExcelProperty(value = "结算账户", index = 2)
    private String account;

    @NotBlank(message="结算金额不能为空")
    @ExcelProperty(value = "结算金额", index = 3)
    private BigDecimal money;

    @NotBlank(message="结算号不能为空")
    @ExcelProperty(value = "结算号", index = 4)
    private String settle;

    @NotBlank(message="备注信息不能为空")
    @ExcelProperty(value = "备注信息", index = 5)
    private String data;
}
