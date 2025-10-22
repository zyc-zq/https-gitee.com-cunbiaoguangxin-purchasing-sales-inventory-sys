package com.zeroone.star.project.query.j8.report;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class SummaryQuery {
//    private String pid;           // 仓储详情
    private String type;          // 单据类型
//    private String classs;         // 所属单据 class和关键字冲突了，所以用classs
//    private String info;          // 所属详情
    private LocalDateTime startTime; // 开始时间
    private LocalDateTime endTime;   // 结束时间
    private String goods;         // 商品
    private String warehouse;     // 仓库
//    private String batch;         // 批次
//    private Integer direction;    // 方向
    private final Integer pageNum = 1;  // 当前页码，默认第一页
    private final Integer pageSize = 10;// 每页大小，默认10条

    // getter 和 setter 方法
}
