package com.zeroone.star.project.dto.j3.purchase;

import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * @Author xiaoliu
 * @Date 2025/10/19 16:15
 * @PackageName:com.zeroone.star.project.dto.j3.purchase
 * @ClassName: PurchaseReturnDetailDTO
 * @Description: 采购退货单详情数据对象
 * @Version 1.0
 */
@ApiModel("采购退货单详情DTO")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PurchaseReturnDetailDTO {

    /**
     * 采购退货单详情id
     */
    @ApiModelProperty(value = "采购退货单详情id",example = "212122")
    private Long id;

    /**
     * 所属id
     */
    @ApiModelProperty(value="所属id",example = "212122")
    private Long pid;

    /**
     * 商品名称
     */
    @ApiModelProperty(value = "商品名称",example = "A4纸123")
    private String name;

    /**
     * 商品编号
     */
    @ApiModelProperty(value = "商品编号",example = "819267")
    private String number;

    /**
     * 规格型号
     */
    @ApiModelProperty(value = "规格型号",example = "qqq")
    private String spec;

    /**
     * 辅助属性
     */
    @ApiModelProperty(value = "辅助属性",example = "xl")
    private String attr;

    /**
     * 单位
     */
    @ApiModelProperty(value = "单位",example = "个")
    private String unit;

    /**
     * 仓库
     */
    @ApiModelProperty(value = "仓库",example = "一仓")
    private Long warehouse;

    /**
     * 单价
     */
    @ApiModelProperty(value = "单价",example = "11")
    private BigDecimal price;

    /**
     * 数量
     */
    @ApiModelProperty(value = "数量",example = "100")
    private BigDecimal nums;

    /**
     * 金额
     */
    @ApiModelProperty(value = "金额",example = "11")
    private BigDecimal total;

    /**
     * 税率
     */
    @ApiModelProperty(value = "税率",example = "0")
    private BigDecimal tax;

    /**
     * 税额
     */
    @ApiModelProperty(value = "税额",example = "0")
    private BigDecimal tat;

    /**
     * 价税合计
     */
    @ApiModelProperty(value = "价税合计",example = "11")
    private BigDecimal tpt;

    /**
     * 备注信息
     */
    @ApiModelProperty(value = "备注信息",example = "已处理")
    private String data;

}

