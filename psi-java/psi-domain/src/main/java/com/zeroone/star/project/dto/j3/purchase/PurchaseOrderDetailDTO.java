package com.zeroone.star.project.dto.j3.purchase;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @Author 唐怀瑟
 * @Data 2025/10/19 19:14
 * @PackageName: com.zeroone.star.project.dto.j3.purchase
 * @CLASSNAME: PurchaseOrderDetailDTO
 * @Description: 获取指定采购订单详情
 * @Version 1.0
 */

@Data
@ApiModel("指定采购订单详情对象")
public class PurchaseOrderDetailDTO {
    @ApiModelProperty(value = "商品编号", example = "123456")
    private String pid;
    @ApiModelProperty(value = "商品名称", example = "小刀")
    private String goods;
    @ApiModelProperty(value = "规格型号", example = "qqq")
    private String spec;
    @ApiModelProperty(value = "辅助属性", example = "红色")
    private String attr;
    @ApiModelProperty(value = "单位", example = "kg")
    private String unit;
    @ApiModelProperty(value = "仓库", example = "一仓")
    private String warehouse;
    @ApiModelProperty(value = "单价", example = "13.5")
    private String price;
    @ApiModelProperty(value = "数量", example = "1")
    private String nums;
    @ApiModelProperty(value = "入库数量", example = "1")
    private String handle;
    @ApiModelProperty(value = "金额", example = "13.5")
    private String amount;
    @ApiModelProperty(value = "税率", example = "0")
    private String tax;
    @ApiModelProperty(value = "税额", example = "0")
    private String tat;
    @ApiModelProperty(value = "价税合计", example = "13.5")
    private String tpt;
    @ApiModelProperty(value = "备注信息", example = "六百六十六")
    private String data;
}
