package com.zeroone.star.project.dto.j6.payment_order;


import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 付款单导入DTO（接收Excel导入数据）
 */
@Data
public class OmyImportDTO {
    @ExcelProperty(value = "ID", index = 0)
    private String id;

    @ExcelProperty(value = "所属组织", index = 1)
    private String frame;

    @ExcelProperty(value = "供应商", index = 2)
    private String supplier;

    @ExcelProperty(value = "单据时间", index = 3)
    private LocalDateTime time;

    @ExcelProperty(value = "单据编号", index = 4)
    private String number;

    @ExcelProperty(value = "单据金额", index = 5)
    private BigDecimal total;

    @ExcelProperty(value = "关联人员", index = 6)
    private String people;

    @ExcelProperty(value = "单据附件", index = 7)
    private String file;

    @ExcelProperty(value = "备注信息", index = 8)
    private String data;

    @ExcelProperty(value = "扩展信息", index = 9)
    private String more;

    @ExcelProperty(value = "审核状态", index = 10)
    private Integer examine; // 0:未审核|1:已审核

    @ExcelProperty(value = "核销状态", index = 11)
    private Integer nucleus; // 0:未核销|1:部分核销|2:已核销

    @ExcelProperty(value = "制单人", index = 12)
    private String user;

    // 包含当前付款单的详情列表
    private List<OmyInfoImportDTO> infoList;
}