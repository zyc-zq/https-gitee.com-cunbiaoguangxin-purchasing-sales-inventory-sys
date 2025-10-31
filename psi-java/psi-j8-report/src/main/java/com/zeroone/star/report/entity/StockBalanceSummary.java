package com.zeroone.star.report.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * VIEW
 * </p>
 *
 * @author fy
 * @since 2025-10-26
 */
@Getter
@Setter
@TableName("stock_balance_summary")
public class StockBalanceSummary implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 商品名称
     */
    @TableField("product_name")
    private String 商品名称;

    /**
     * 商品编号
     */
    private String 商品编号;

    /**
     * 规格型号
     */
    private String 规格型号;

    /**
     * 商品单位[*:常规单位|-1:多单位]
     */
    private String 单位;

    /**
     * 仓库名称
     */
    private String 仓库;

    private BigDecimal 仓库库存数量;

    private BigDecimal 仓库存成本;

    private BigDecimal 仓库总成本;

    private BigDecimal 汇总数量;

    private BigDecimal 汇总总成本;

    private BigDecimal 汇总成本;

    private String 汇总;


}
