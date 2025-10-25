package com.zeroone.star.purchase.DO;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Date;

/**
 * @Author: a
 * @CreateTime: 2025-10-25
 * @Description: 账户实体类
 * @Version: 1.0
 */
@Getter
@Setter
@TableName("account")
public class Account {

    /**
     * 账户id
     */
    @TableId(value = "id", type = IdType.AUTO)
    @NotBlank(message = "账户id不能为空")
    private String id;

    /**
     * 账户名称
     */
    @NotBlank(message = "账户名称不能为空")
    private String name;

    /**
     * 账户编号
     */
    @NotBlank(message = "账户编号不能为空")
    private String number;

    /**
     * 所属组织
     */
    @NotBlank(message = "所属组织不能为空")
    private String frame;

    /**
     * 余额日期
     */
    @NotNull(message = "余额日期不能为空")
    private Date time;

    /**
     * 期初余额
     */
    @NotNull(message = "期初余额不能为空")
    private BigDecimal initial;

    /**
     * 账户余额
     */
    private BigDecimal balance;

    /**
     * 备注信息
     */
    private String data;
}
