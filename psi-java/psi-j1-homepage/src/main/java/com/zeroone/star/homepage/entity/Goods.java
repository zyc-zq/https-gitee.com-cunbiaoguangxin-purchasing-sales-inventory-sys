package com.zeroone.star.homepage.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 商品
 * </p>
 *
 * @author heavydrink
 * @since 2025-10-22
 */
@Getter
@Setter
public class Goods implements Serializable {

    private static final long serialVersionUID = 1L;

    private String id;

    /**
     * 商品名称
     */
    private String name;

    /**
     * 拼音信息
     */
    private String py;

    /**
     * 商品编号
     */
    private String number;

    /**
     * 规格型号
     */
    private String spec;

    /**
     * 商品类别
     */
    private String category;

    /**
     * 商品品牌
     */
    private String brand;

    /**
     * 商品单位[*:常规单位|-1:多单位]
     */
    private String unit;

    /**
     * 采购价格
     */
    private BigDecimal buy;

    /**
     * 销售价格
     */
    private BigDecimal sell;

    /**
     * 商品条码
     */
    private String code;

    /**
     * 商品货位
     */
    private String location;

    /**
     * 库存阈值
     */
    private BigDecimal stock;

    /**
     * 产品类型[0:常规商品|1:服务商品]
     */
    private Boolean type;

    /**
     * 备注信息
     */
    private String data;

    /**
     * 商品图像
     */
    private String imgs;

    /**
     * 图文详情
     */
    private String details;

    /**
     * 多单位配置
     */
    private String units;

    /**
     * 折扣策略
     */
    private String strategy;

    /**
     * 序列产品[0:关闭|1:启用]
     */
    private Boolean serial;

    /**
     * 批次产品[0:关闭|1:启用]
     */
    private Boolean batch;

    /**
     * 有效期[0:关闭|1:启用]
     */
    private Boolean validity;

    /**
     * 保质期
     */
    private Integer protect;

    /**
     * 预警阀值
     */
    private Integer threshold;

    /**
     * 扩展信息
     */
    private String more;


}
