package com.zeroone.star.reportmanagement.entity.salesreport;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * 客户
 * @author rainsilent
 * @date 2025/10/22
 */
@Getter
@Setter
@TableName("customer")
public class CustomerDO {
    /**
     * 唯一id
     */
    @TableId(value = "id")
    private String id;
    /**
     * 客户名称
     */
    @TableId(value = "name")
    private String name;
    /**
     * 拼音信息
     */
    @TableId(value = "py")
    private String py;
    /**
     * 客户编号
     */
    @TableId(value = "number")
    private String number;
    /**
     * 所属组织
     */
    @TableId(value = "frame")
    private String frame;
    /**
     * 所属用户
     */
    @TableId(value = "user")
    private String user;
    /**
     * 客户类别
     */
    @TableId(value = "category")
    private String category;
    /**
     * 客户等级
     */
    @TableId(value = "grade")
    private String grade;
    /**
     * 开户银行
     */
    @TableId(value = "bank")
    private String bank;
    /**
     * 银行账号
     */
    @TableId(value = "account")
    private String account;
    /**
     * 纳税号码
     */
    @TableId(value = "tax")
    private String tax;
    /**
     * 备注信息
     */
    @TableId(value = "data")
    private String data;
    /**
     * 联系资料
     */
    @TableId(value = "contacts")
    private String contacts;
    /**
     * 应收款余额
     */
    @TableId(value = "balance")
    private BigDecimal balance;
    /**
     * 拓展信息
     */
    @TableId(value = "more")
    private String more;
}
