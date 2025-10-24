package com.zeroone.star.purchase.DO;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @Author: 小王
 * @description: 采购订单详情实体
 * @create: 2025-10-24
 * @Version: 1.0
 **/
@Data
@ApiModel("采购订单详情实体")
public class borInfoDO {
    @ApiModelProperty(value = "辅助属性", example = "颜色-红色")
    private String attr;

    @ApiModelProperty(value = "备注信息", example = "特殊备注内容")
    private String data;

    @ApiModelProperty(value = "折扣率", example = "0.80")
    private Double discount;

    @ApiModelProperty(value = "折扣额", example = "100.0000")
    private Double dsc;

    @ApiModelProperty(value = "所属商品", example = "商品A")
    private String goods;

    @ApiModelProperty(value = "入库数量", example = "50.0000")
    private Double handle;

    @ApiModelProperty(value = "主键ID", example = "40001")
    private String id;

    @ApiModelProperty(value = "数量", example = "100.0000")
    private Double nums;

    @ApiModelProperty(value = "所属ID", example = "30001")
    private String pid;

    @ApiModelProperty(value = "单价", example = "20.0000")
    private Double price;

    @ApiModelProperty(value = "税额", example = "10.0000")
    private Double tat;

    @ApiModelProperty(value = "税率", example = "0.13")
    private Double tax;

    @ApiModelProperty(value = "金额", example = "2000.0000")
    private Double total;

    @ApiModelProperty(value = "价税合计", example = "2260.0000")
    private Double tpt;

    @ApiModelProperty(value = "单位", example = "个")
    private String unit;

    @ApiModelProperty(value = "仓库", example = "一号仓库")
    private String warehouse;

}
