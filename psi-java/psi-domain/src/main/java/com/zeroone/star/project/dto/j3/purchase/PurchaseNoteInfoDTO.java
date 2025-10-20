package com.zeroone.star.project.dto.j3.purchase;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * @author 小阳
 * @date 2025/10/19 14:57
 * @description 采购单详情列表参数
 * Version: 1.0
 */

@ApiModel("采购单详情列表参数")
@Data
public class PurchaseNoteInfoDTO {
    @ApiModelProperty(value = "采购单详情id", example = "01")
    private String id;

    @ApiModelProperty(value = "所属采购单id", example = "PO20251019001")
    private String pid;

    @ApiModelProperty(value = "关联采购订单id", example = "PO20251019001")
    private String source;

    @ApiModelProperty(value = "所属商品id", example = "GOODS001")
    private String goods;

    @ApiModelProperty(value = "商品辅助属性（如颜色、规格等）", example = "红色,XL")
    private String attr;

    @ApiModelProperty(value = "商品单位", example = "个")
    private String unit;

    @ApiModelProperty(value = "仓库id", example = "WH003")
    private String warehouse;

    @ApiModelProperty(value = "商品批次号", example = "B20251019001")
    private String batch;

    @ApiModelProperty(value = "生产日期", example = "2025-10-01")
    private LocalDate mfd;

    @ApiModelProperty(value = "商品单价", example = "99.9900")
    private BigDecimal price;

    @ApiModelProperty(value = "采购数量", example = "50.0000")
    private BigDecimal nums;

    @ApiModelProperty(value = "商品序列号（多个用逗号分隔）", example = "SN1001,SN1002,SN1003")
    private String serial;

    @ApiModelProperty(value = "折扣率（百分比）", example = "9.50")
    private BigDecimal discount;

    @ApiModelProperty(value = "折扣额", example = "249.9800")
    private BigDecimal dsc;

    @ApiModelProperty(value = "采购金额（未税）", example = "4749.5200")
    private BigDecimal total;

    @ApiModelProperty(value = "税率（百分比）", example = "13.00")
    private BigDecimal tax;

    @ApiModelProperty(value = "税额", example = "617.4400")
    private BigDecimal tat;

    @ApiModelProperty(value = "价税合计", example = "5366.9600")
    private BigDecimal tpt;

    @ApiModelProperty(value = "备注信息", example = "季度常规补货")
    private String data;

    @ApiModelProperty(value = "退货数量", example = "2.0000")
    private BigDecimal retreat;
}
