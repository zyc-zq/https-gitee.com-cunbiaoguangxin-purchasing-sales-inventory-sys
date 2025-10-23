package com.zeroone.star.reportmanagement.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 收发统计表
 * @author yu
 * @date 2025/10/23
 */
@Getter
@Setter
@TableName("summary")
public class SummaryDO {

    /**
     * 主键ID
     */
    @TableId(value = "id")
    private String id;

    /**
     * 仓储详情ID
     */
    private String pid;

    /**
     * 单据类型
     */
    private String type;

    /**
     * 所属单据
     */
    @TableField(value = "class")
    private String clazz;

    /**
     * 所属详情
     */
    private String info;

    /**
     * 单据时间
     */
    private LocalDateTime time;

    /**
     * 所属商品
     */
    private String goods;

    /**
     * 辅助属性
     */
    private String attr;

    /**
     * 所属仓库
     */
    private String warehouse;

    /**
     * 批次
     */
    private String batch;

    /**
     * 生产日期
     */
    private LocalDateTime mfd;

    /**
     * 序列号
     */
    private String serial;

    /**
     * 方向[0:出|1:入]
     */
    private Integer direction;

    /**
     * 基础单价
     */
    private BigDecimal price;

    /**
     * 基础数量
     */
    private BigDecimal nums;

    /**
     * 单位成本
     */
    private BigDecimal uct;

    /**
     * 基础成本
     */
    private BigDecimal bct;

    /**
     * 结存组
     */
    private String exist;

    /**
     * 结余组
     */
    private String balance;

    /**
     * 先进先出数量
     */
    private BigDecimal handle;
}
