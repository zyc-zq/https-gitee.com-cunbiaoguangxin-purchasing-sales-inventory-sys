package com.zeroone.star.report.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * VIEW
 * </p>
 *
 * @author fy
 * @since 2025-11-03
 */
@Getter
@Setter
@TableName("product_stock_balance_view")
public class ProductStockBalanceView implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 商品名称
     */
    private String productName;

    /**
     * 商品编号
     */
    private String productCode;

    /**
     * 规格型号
     */
    private String specification;

    /**
     * 商品单位[*:常规单位|-1:多单位]
     */
    private String unit;

    private String warehouseId;

    /**
     * 仓库名称
     */
    private String warehouseName;

    private BigDecimal warehouseStockQty;

    private BigDecimal warehouseStockCost;

    private BigDecimal warehouseTotalCost;

    private BigDecimal totalStockQty;

    private BigDecimal totalStockCost;

    private BigDecimal totalCost;

    private String productUniqueId;

    private LocalDateTime queryDate;


}
