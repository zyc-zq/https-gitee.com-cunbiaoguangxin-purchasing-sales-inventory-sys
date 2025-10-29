package com.zeroone.star.project.dto.j8.report;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

//用到了一张表：summary
@Data
@ApiModel(description = "收发明细报表数据传输对象")
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class StockDetailDTO {
    @ApiModelProperty(value = "仓储详情", example = "STO001", required = false)
    private String pid;           // 仓储详情

    @ApiModelProperty(value = "单据类型", example = "采购订单", required = false)
    private String type;          // 单据类型

    @ApiModelProperty(value = "所属单据", example = "PO2023001", required = false)
    private String classs;         // 所属单据 class和关键字冲突了，所以加个s

    @ApiModelProperty(value = "所属详情", example = "详细说明信息", required = false)
    private String info;          // 所属详情

    @ApiModelProperty(value = "单据时间", example = "2023-01-01T00:00:00", required = false)
    private LocalDateTime time;   // 单据时间

    @ApiModelProperty(value = "所属商品", example = "iPhone 15", required = false)
    private String goods;         // 所属商品

    @ApiModelProperty(value = "辅助属性", example = "红色,128GB", required = false)
    private String attr;          // 辅助属性

    @ApiModelProperty(value = "所属仓库", example = "北京仓", required = false)
    private String warehouse;     // 所属仓库

    @ApiModelProperty(value = "批次", example = "BATCH2023001", required = false)
    private String batch;         // 批次

    @ApiModelProperty(value = "生产日期", example = "2023-01-01", required = false)
    private LocalDate mfd;        // 生产日期

    @ApiModelProperty(value = "序列号", example = "SN123456789", required = false)
    private String serial;        // 序列号

    @ApiModelProperty(value = "方向[0:出|1:入]", example = "1", required = false)
    private Integer direction;    // 方向[0:出|1:入]

    @ApiModelProperty(value = "基础单价", example = "999.99", required = false)
    private BigDecimal price;     // 基础单价

    @ApiModelProperty(value = "基础数量", example = "10.00", required = false)
    private BigDecimal nums;      // 基础数量

    @ApiModelProperty(value = "单位成本", example = "899.99", required = false)
    private BigDecimal uct;       // 单位成本

    @ApiModelProperty(value = "基础成本", example = "8999.90", required = false)
    private BigDecimal bct;       // 基础成本

    @ApiModelProperty(value = "结存组", example = "EXIST001", required = false)
    private String exist;         // 结存组

    @ApiModelProperty(value = "结余组", example = "BALANCE001", required = false)
    private String balance;       // 结余组

    @ApiModelProperty(value = "先进先出", example = "100.00", required = false)
    private BigDecimal handle;    // 先进先出

    @ApiModelProperty(value = "主键", example = "1", required = false)
    private String id;            // 主键

    // getter 和 setter 方法
}
