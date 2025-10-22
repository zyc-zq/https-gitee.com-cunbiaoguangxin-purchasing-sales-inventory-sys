package com.zeroone.star.project.vo.j8.report;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class SummaryVO {
    private String pid;           // 仓储详情
    private String type;          // 单据类型
    private String classs;         // 所属单据 class和关键字冲突了，所以用classs
    private String info;          // 所属详情
    private String timeStr;       // 格式化后的单据时间
    private String goods;         // 所属商品
    private String attr;          // 辅助属性
    private String warehouse;     // 所属仓库
    private String batch;         // 批次
    private String mfdStr;        // 格式化后的生产日期
    private String serial;        // 序列号
    private String directionDesc; // 方向描述（出/入）
    private BigDecimal price;     // 基础单价
    private BigDecimal nums;      // 基础数量
    private BigDecimal uct;       // 单位成本
    private BigDecimal bct;       // 基础成本
    private String exist;         // 结存组
    private String balance;       // 结余组
    private BigDecimal handle;    // 先进先出

    // getter 和 setter 方法
}
