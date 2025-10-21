package com.zeroone.star.project.dto.j3.purchase;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @Author: 小王
 * @description: 采购订单参数列表
 * @create: 2025-10-20
 * @Version: 1.0
 **/
@Data
@ApiModel("采购订单详情参数列表")
public class BorInfoDTO {

    @ApiModelProperty(value = "id",example = "1")
    private String id;

    @ApiModelProperty(value = "所属ID",example = "1")
    private String pid;

    @ApiModelProperty(value = "所属商品")
    private String goods;

    @ApiModelProperty(value = "辅助属性")
    private String attr;

    @ApiModelProperty(value = "单位")
    private String unit;

    @ApiModelProperty(value = "仓库")
    private String warehouse;

    @ApiModelProperty(value = "单价")
    private Double price;

    @ApiModelProperty(value = "数量")
    private Double nums;

    @ApiModelProperty(value = "折扣率")
    private Double discount;

    @ApiModelProperty(value = "折扣额")
    private Double des;

    @ApiModelProperty(value = "金额")
    private Double total;

    @ApiModelProperty(value = "税率")
    private Double tax;

    @ApiModelProperty(value = "税额")
    private Double tat;

    @ApiModelProperty(value = "价税合计")
    private Double tpt;

    @ApiModelProperty(value = "备注信息")
    private String data;

    @ApiModelProperty(value = "入库信息")
    private Double handle;
}
