package com.zeroone.star.supportinfo.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 辅助属性[商品]
 * </p>
 *
 * @author hh
 * @since 2025-10-24
 */
@Getter
@Setter
@TableName("attr")
public class Attr implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId("id")
    private String id;

    /**
     * 所属商品
     */
    @TableField("pid")
    private String pid;

    /**
     * 属性名称
     */
    @TableField("name")
    private String name;

    /**
     * 采购价格
     */
    @TableField("buy")
    private BigDecimal buy;

    /**
     * 销售价格
     */
    @TableField("sell")
    private BigDecimal sell;

    /**
     * 条形码
     */
    @TableField("code")
    private String code;


}
