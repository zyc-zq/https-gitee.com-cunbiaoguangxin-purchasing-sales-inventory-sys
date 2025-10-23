package com.zeroone.star.reportmanagement.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 采购订单
 * @author yu
 * @date 2025/10/23
 */
@Getter
@Setter
@TableName("bor")
public class BorDO {

    /**
     * 主键ID
     */
    @TableId(value = "id")
    private String id;

    /**
     * 关联单据|Sor
     */
    private String source;

    /**
     * 所属组织
     */
    private String frame;

    /**
     * 供应商
     */
    private String supplier;

    /**
     * 单据时间
     */
    private LocalDateTime time;

    /**
     * 单据编号
     */
    private String number;

    /**
     * 单据金额
     */
    private BigDecimal total;

    /**
     * 实际金额
     */
    private BigDecimal actual;

    /**
     * 关联人员
     */
    private String people;

    /**
     * 到货时间
     */
    private LocalDateTime arrival;

    /**
     * 物流信息
     */
    private String logistics;

    /**
     * 单据附件
     */
    private String file;

    /**
     * 备注信息
     */
    private String data;

    /**
     * 扩展信息
     */
    private String more;

    /**
     * 审核状态[0:未审核|1:已审核]
     */
    private int examine;

    /**
     * 入库状态[0:未入库|1:部分入库|2:已入库|3:关闭]
     */
    private int state;

    /**
     * 制单人
     */
    private String user;
}
