package com.zeroone.star.project.dto.j3.purchase;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.poi.hpsf.Decimal;

import java.math.BigDecimal;

/**
 * <p>
 * 描述：采购订单详情输数据对象
 * </p>
 * @author xiaoke
 * @version 1.0.0
 */
@Data
@ApiModel("采购订单详情对象")
@AllArgsConstructor
@NoArgsConstructor
public class PurchaseOrderInfoDTO {

    /**
     * 所属商品
     */
    @ApiModelProperty(value = "所属商品", example = "1", required = true)
    private String goods;

    /**
     *  单位
     */
    @ApiModelProperty(value = "单位", example = "kg", required = true)
    private String unit;

    /**
     * 仓库
     */
    @ApiModelProperty(value = "仓库", example = "1", required = true)
    private String warehouse;

    /**
     * 单价
     */
    @ApiModelProperty(value = "单价", example = "10.0", required = true)
    private BigDecimal price;

    /**
     * 数量
     */
    @ApiModelProperty(value = "数量", example = "1.0", required = true)
    private Decimal nums;

    /**
     * 折扣率
     */
    @ApiModelProperty(value = "折扣率", example = "10.0")
    private BigDecimal discount;

    /**
     * 折扣额
     */
    @ApiModelProperty(value = "折扣额", example = "1")
    private BigDecimal dsc;

    /**
     * 金额
     */
    @ApiModelProperty(value = "金额", example = "10.0", required = true)
    private Decimal total;

    /**
     * 税率
     */
    @ApiModelProperty(value = "税率", example = "10")
    private BigDecimal tax;

    /**
     * 税额
     */
    @ApiModelProperty(value = "税额", example = "1.0")
    private BigDecimal tat;

    /**
     * 价税合计
     */
    @ApiModelProperty(value = "价税合计", example = "10.0", required = true)
    private BigDecimal tpt;

    /**
     * 备注信息
     */
    @ApiModelProperty(value = "备注信息", example = "无")
    private String data;


}
