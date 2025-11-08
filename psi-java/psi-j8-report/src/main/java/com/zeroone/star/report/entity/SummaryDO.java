package com.zeroone.star.report.entity;

import cn.hutool.core.date.DateTime;
import com.alibaba.nacos.shaded.org.checkerframework.checker.formatter.qual.Format;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Date;

@Data
public class SummaryDO {
    private String pid;           // 单据编号
    private String type;          // 单据类型
    private String classs;        // 所属组织ID
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private LocalDate time;        // 单据时间
    private String goods;         // 商品名称
    private String attr;          // 辅助属性
    private String warehouse;     // 所属仓库
    private Integer direction;    // 方向[0:出|1:入]
    private BigDecimal price;     // 基础单价
    private BigDecimal nums;      // 基础数量
    private BigDecimal uct;       // 汇总成本
    private BigDecimal bct;       // 汇总数量组
    private BigDecimal handle;    // 先进先出
    private String unit;          //单位
}
