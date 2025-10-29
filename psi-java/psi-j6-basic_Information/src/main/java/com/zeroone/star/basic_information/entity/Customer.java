package com.zeroone.star.basic_information.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;

@Getter
@Setter
public class Customer implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 客户名称
     */
    private String name;

    /**
     * 拼音信息
     */
    private String py;

    /**
     * 客户编号
     */
    private String number;

    /**
     * 所属组织
     */
    private Integer frame;

    /**
     * 所属用户
     */
    private Integer user;

    /**
     * 客户类别
     */
    private String category;

    /**
     * 客户等级
     */
    private String grade;

    /**
     * 开户银行
     */
    private String bank;

    /**
     * 银行账号
     */
    private String account;

    /**
     * 纳税号码
     */
    private String tax;

    /**
     * 备注信息
     */
    private String data;

    /**
     * 联系资料
     */
    private String contacts;

    /**
     * 应付款余额
     */
    private Double balance;

    /**
     * 扩展信息
     */
    private String more;

}
