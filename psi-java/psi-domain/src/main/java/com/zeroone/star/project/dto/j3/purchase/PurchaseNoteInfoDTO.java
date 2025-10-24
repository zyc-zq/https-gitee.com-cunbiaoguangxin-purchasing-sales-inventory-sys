package com.zeroone.star.project.dto.j3.purchase;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 采购单主表数据传输对象（对应buy_info表）
 * @author: TWTW
 *  @date: 2025/10/24
 */
@Data
@ApiModel(description = "采购单明细数据传输对象（对应 buy_info表）")
public class PurchaseNoteInfoDTO {

    @ApiModelProperty(value = "关联详情ID", required = true, example = "0")
    private Integer source;

    @ApiModelProperty(value = "所属商品ID", required = true, example = "3")
    private Integer goods;

    @ApiModelProperty(value = "辅助属性", required = true, example = "")
    private String attr;

    @ApiModelProperty(value = "商品单位", required = true, example = "个")
    private String unit;

    @ApiModelProperty(value = "仓库ID", required = true, example = "1")
    private Integer warehouse;

    @ApiModelProperty(value = "批次号", required = true, example = "1")
    private String batch;

    @ApiModelProperty(value = "商品单价", required = true, example = "2.0000")
    private BigDecimal price;

    @ApiModelProperty(value = "商品数量", required = true, example = "1.0000")
    private BigDecimal nums;

    @ApiModelProperty(value = "折扣率", required = true, example = "0.00")
    private BigDecimal discount;

    @ApiModelProperty(value = "折扣额", required = true, example = "0.0000")
    private BigDecimal dsc;

    @ApiModelProperty(value = "商品金额", required = true, example = "2.0000")
    private BigDecimal total;

    @ApiModelProperty(value = "税率", required = true, example = "0.00")
    private BigDecimal tax;

    @ApiModelProperty(value = "税额", required = true, example = "0.0000")
    private BigDecimal tat;

    @ApiModelProperty(value = "价税合计", required = true, example = "2.0000")
    private BigDecimal tpt;

    @ApiModelProperty(value = "备注", required = true, example = "备注")
    private String data;

    @ApiModelProperty(value = "生产日期（时间戳，由字符串日期转换而来）", required = true, example = "1760928000")
    private Integer mfd;

    @ApiModelProperty(value = "序列号（JSON数组字符串）", required = true, example = "[]")
    private String serial;

//    @ApiModelProperty(value = "退货数量（新增时默认0，无需前端传入）", required = false, example = "0.0000")
//    private BigDecimal returnQty = BigDecimal.ZERO; // 后端默认赋值0
}