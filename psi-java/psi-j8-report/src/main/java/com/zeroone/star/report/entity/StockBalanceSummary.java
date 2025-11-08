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
   @TableField("productname")
    private String 商品名称;

    /**
     * 商品编号
     */
    @TableField("productcode")
    private String 商品编号;

    /**
     * 规格型号
     */
    @TableField("specification")
    private String 规格型号;

    /**
     * 商品单位[*:常规单位|-1:多单位]
     */
    @TableField("unit")
    private String 单位;

    /**
     * 仓库名称
     */
    @TableField("warehouse")
    private String 仓库;
    @TableField("quantity")
    private BigDecimal 仓库库存数量;
    @TableField("cost")
    private BigDecimal 仓库存成本;
    @TableField("totalcost")
    private BigDecimal 仓库总成本;
    @TableField("allquantity")
    private BigDecimal 汇总数量;
    @TableField("alltotalcost")
    private BigDecimal 汇总总成本;
    @TableField("allcost")
    private BigDecimal 汇总成本;
    @TableField("total_summary")
    private String 汇总;


}
