package com.zeroone.star.project.dto.j6.payment_order;


import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 付款单导入DTO（接收Excel导入数据）
 */
@Data
public class OmyImportDTO {
    @NotBlank(message = "付款单ID不能为空")
    @ExcelProperty(value = "ID", index = 0)
    private String id;

    @NotBlank(message = "所属组织不能为空")
    @ExcelProperty(value = "所属组织", index = 1)
    private String frame;

    @NotBlank(message = "供应商不能为空")
    @ExcelProperty(value = "供应商", index = 2)
    private String supplier;

    @NotBlank(message = "单据时间不能为空")
    @ExcelProperty(value = "单据时间", index = 3)
    private LocalDateTime time;

    @NotBlank(message = "单据编号不能为空")
    @ExcelProperty(value = "单据编号", index = 4)
    private String number;

    @NotBlank(message = "单据金额不能为空")
    @ExcelProperty(value = "单据金额", index = 5)
    private BigDecimal total;

    @NotBlank(message = "关联人员不能为空")
    @ExcelProperty(value = "关联人员", index = 6)
    private String people;

    @NotBlank(message = "单据附件不能为空")
    @ExcelProperty(value = "单据附件", index = 7)
    private String file;

    @NotBlank(message = "备注信息不能为空")
    @ExcelProperty(value = "备注信息", index = 8)
    private String data;

    @NotBlank(message = "扩展信息不能为空")
    @ExcelProperty(value = "扩展信息", index = 9)
    private String more;

    @NotBlank(message = "审核状态不能为空")
    @ExcelProperty(value = "审核状态", index = 10)
    private Integer examine; // 0:未审核|1:已审核

    @NotBlank(message = "核销状态不能为空")
    @ExcelProperty(value = "核销状态", index = 11)
    private Integer nucleus; // 0:未核销|1:部分核销|2:已核销

    @NotBlank(message = "制单人不能为空")
    @ExcelProperty(value = "制单人", index = 12)
    private String user;

    // 包含当前付款单的详情列表
    private List<OmyInfoImportDTO> infoList;
}