package com.zeroone.star.report.entity;

import cn.hutool.core.date.DateTime;
import com.alibaba.nacos.shaded.org.checkerframework.checker.formatter.qual.Format;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class SummaryDO {
    private String pid;           // 单据编号
    private String type;          // 单据类型
    private String classs = "默认组织";        // 所属组织
    private String info;          // 往来单位
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date time;        // 单据时间
    private String goods;         // 所属商品
    private String attr;          // 辅助属性
    private String warehouse;     // 所属仓库
    private String batch;         // 批次
    private Date mfd;             // 生产日期
    private String serial;        // 序列号
    private Integer direction;    // 方向[0:出|1:入]
    private BigDecimal price;     // 基础单价
    private BigDecimal nums;      // 基础数量
    private BigDecimal uct;       // 单位成本
    private BigDecimal bct;       // 基础成本
    private String exist;         // 结存组
    private String balance;       // 结余组
    private BigDecimal handle;    // 先进先出
    private String id;            // 主键ID
}
