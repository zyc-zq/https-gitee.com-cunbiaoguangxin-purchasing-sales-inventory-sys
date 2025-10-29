package com.zeroone.star.finance.entity;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 购销发票导出的DTO
 * 涉及数据库表：invoice（发票表）、buy（采购表）、supplier（供应商表）
 * 多表的查询
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Api("购销发票导出的实际对象")
public class InvoiceExportDTO {

    @ApiModelProperty(value = "单据编号", example = "233")
    @ExcelProperty("单据编号") // 导出Excel时的中文表头
    private String id;

    @ApiModelProperty(value = "单据类型（如：buy=采购，sell=销售）", example = "buy")
    @ExcelProperty("单据类型")
    private String type;

    @ApiModelProperty(value = "所属单据编号（关联采购表/销售表的ID）", example = "127")
    @ExcelProperty("所属单据编号")
    private String clazz;

    @ApiModelProperty(value = "开票时间", example = "2025-08-07 14:30:00")
    @ExcelProperty("开票时间")
    private LocalDateTime time;

    @ApiModelProperty(value = "发票号码", example = "11")
    @ExcelProperty("发票号码")
    private String number;

    @ApiModelProperty(value = "发票抬头", example = "ABC001")
    @ExcelProperty("发票抬头")
    private String title;

    @ApiModelProperty(value = "开票金额（元）", example = "123.45")
    @ExcelProperty("开票金额（元）")
    private BigDecimal money;

    @ApiModelProperty(value = "发票附件路径", example = "/upload/xxx.txt")
    @ExcelProperty("发票附件路径")
    private String file;

    @ApiModelProperty(value = "备注信息", example = "备注test")
    @ExcelProperty("备注信息")
    private String data;

    @ApiModelProperty(value = "所属组织（来自采购表）", example = "组织test")
    @ExcelProperty("所属组织")
    private String frame;

    @ApiModelProperty(value = "采购单号（来自采购表）", example = "CCB2508071041385")
    @ExcelProperty("采购单号")
    private String infoNumber;

    @ApiModelProperty(value = "采购总金额（元，来自采购表）", example = "123.45")
    @ExcelProperty("采购总金额（元）")
    private BigDecimal total;

    @ApiModelProperty(value = "供应商名称（来自供应商表）", example = "小王")
    @ExcelProperty("供应商名称")
    private String name;
}