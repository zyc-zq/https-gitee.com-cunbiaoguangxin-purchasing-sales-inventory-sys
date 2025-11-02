package com.zeroone.star.project.dto.j3.purchase;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

/**
 * 导出采购订单详细报表DTO
 * @author: 加减法
 * @date: 2023/5/19 11:04
 */
@Data
@ApiModel("采购订单详细报表DTO")
public class PurchaseOrderExcelInfoDTO {

    /**
     * 供应商
     */
    @NotBlank(message = "供应商不能为空")
    @ApiModelProperty(value = "供应商", example = "张三", required = true)
    private String supplier;

    /**
     * 单据日期
     * 对应数据库bor字段time
     */
    @NotBlank(message = "单据日期不能为空")
    @ApiModelProperty(value = "单据日期", example = "2023-05-19", required = true)
    private String dateTime;

    /**
     * 单据编号
     * 对应数据库bor字段number
     */
    @NotBlank(message = "单据编号不能为空")
    @ApiModelProperty(value = "单据编号", example = "1", required = true)
    private String billNum;

    /**
     * 所属商品
     */
    @NotBlank(message = "所属商品不能为空")
    @ApiModelProperty(value = "所属商品", example = "小刀", required = true)
    private String goods;

    /**
     * 商品编号
     * 对应数据库goods字段number
     */
    @ApiModelProperty(value = "商品编号", example = "0001")
    private String goodsNum;

    /**
     * 规格型号
     */
    @ApiModelProperty(value = "规格型号", example = "DJ-0001")
    private String spec;

    /**
     * 辅助属性
     */
    @ApiModelProperty(value = "辅助属性", example = "红色")
    private String attr;

    /**
     * 商品单位
     */
    @NotBlank(message = "商品单位不能为空")
    @ApiModelProperty(value = "商品单位", example = "kg", required = true)
    private String unit;

    /**
     * 仓库
     */
    @NotBlank(message = "仓库不能为空")
    @ApiModelProperty(value = "仓库", example = "1号仓库", required = true)
    private String warehouse;

    /**
     * 单价
     */
    @NotNull(message = "单价不能为空")
    @ApiModelProperty(value = "单价", example = "10.0", required = true)
    private BigDecimal price;

    /**
     * 数量
     */
    @NotNull(message = "数量不能为空")
    @ApiModelProperty(value = "数量", example = "1.0", required = true)
    private BigDecimal nums;

    /**
     * 入库数量
     */
    @ApiModelProperty(value = "入库数量", example = "1")
    private BigDecimal inNums;

    /**
     * 折扣率
     */
    @ApiModelProperty(value = "折扣率", example = "0.8")
    private BigDecimal discount;

    /**
     * 折扣额
     */
    @ApiModelProperty(value = "折扣额", example = "1")
    private BigDecimal dsc;

    /**
     * 金额
     */
    @ApiModelProperty(value = "金额", example = "10.0")
    private BigDecimal commonTotal;

    /**
     * 单据金额
     * 对应数据库bor字段total
     */
    @ApiModelProperty(value = "单据金额", example = "10.0")
    private BigDecimal billTotal;

    /**
     * 实际金额
     * 对应数据库bor字段actual
     */
    @ApiModelProperty(value = "实际金额", example = "10.0")
    private BigDecimal actualTotal;

    /**
     * 关联人员
     */
    @ApiModelProperty(value = "关联人员", example = "1")
    private String people;

    /**
     * 到货日期
     */
    private String arrival;

    /**
     * 物流信息
     */
    private String logistics;

    /**
     * 备注信息
     * 对应数据库bor字段data
     */
    @ApiModelProperty(value = "备注信息", example = "无")
    private String remarkData;
}
