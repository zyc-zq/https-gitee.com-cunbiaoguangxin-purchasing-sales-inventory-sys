package com.zeroone.star.project.vo.j8.report;

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;

@Data
public class SummaryVO {
    private String type;           // 单据类型
    private String classs;          // 所属组织（对应数据库中的 class 字段）, 对应数据库中的 class 字段
    private String info;           // 往来单位（对应数据库中的 info 字段）
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private String timeStr;        // 单据时间（格式化后的字符串）
    private String pid;            // 单据编号（对应数据库中的 pid 字段）
    private String goods;          // 商品名称
    private String attr;           // 辅助属性
    private String warehouse;      // 仓库
    private String unit = "个";    // 单位（可从基础数量或单价推断，如“件”、“箱”等）???
    private BigDecimal uct;        // 入库成本（单位成本）
    private BigDecimal nums;       // 入库数量（基础数量）
    private BigDecimal bct;        // 入库总成本（基础成本）
    private BigDecimal outUct;     // 出库成本
    private BigDecimal outNums;    // 出库数量
    private BigDecimal outBct;     // 出库总成本
    private BigDecimal totalBct;   // 汇总成本
    private BigDecimal totalNums;  // 汇总数量
    private BigDecimal totalCost;  // 汇总总成本

    // getter 和 setter 方法
}
