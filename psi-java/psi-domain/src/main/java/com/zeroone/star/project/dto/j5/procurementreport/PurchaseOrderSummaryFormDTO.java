package com.zeroone.star.project.dto.j5.procurementreport;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
@ApiModel("采购订单汇总表数据对象")
public class PurchaseOrderSummaryFormDTO {
    @ApiModelProperty(value = "商品名称", example = "衬衫")
    private String goods;
    @ApiModelProperty(value = "辅助属性", example = "XL")
    private String attr;
    @ApiModelProperty(value = "仓库", example = "1号仓库")
    private String warehouse;
    @ApiModelProperty(value = "单位", example = "件")
    private String unit;

    @ApiModelProperty("采购单")
    private List<OrderInfo> purchaseOrders;
    @ApiModelProperty("采购退货单")
    private List<OrderInfo> purchaseReturnOrders;
    @ApiModelProperty("汇总信息")
    private SummaryInfo summary;

    /**
     * 内部类：采购单或采购退货单信息
     */
    @Data
    @ApiModel("订单信息 DTO")
    public static class OrderInfo {
        @ApiModelProperty("单价")
        private BigDecimal price;
        @ApiModelProperty("数量")
        private Integer quantity;
        @ApiModelProperty("金额")
        private BigDecimal amount;
    }

    /**
     * 内部类：汇总信息
     */
    @Data
    @ApiModel("汇总信息 DTO")
    public static class SummaryInfo {
        @ApiModelProperty("数量")
        private Integer quantity;
        @ApiModelProperty("金额")
        private BigDecimal amount;
    }
}
