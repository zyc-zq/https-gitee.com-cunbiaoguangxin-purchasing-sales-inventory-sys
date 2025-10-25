package com.zeroone.star.purchase.DO;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import java.math.BigDecimal;
import java.util.Date;

/**
 * @Author: a
 * @CreateTime: 2025-10-25
 * @Description: 账户详细信息实体类
 * @Version: 1.0
 */
@Getter
@Setter
@TableName("account_info")
public class AccountInfo {

    /**
     * 主键id
     */
    @TableId(value = "id", type = IdType.AUTO)
    @NotBlank(message = "主键id不能为空")
    private String id;

    /**
     * 所属账户
     */
    @NotBlank(message = "所属账户不能为空")
    private String pid;

    /**
     * 单据类型
     */
    @NotBlank(message = "单据类型不能为空")
    private String type;

    /**
     * 所属类
     */
    @NotBlank(message = "所属类不能为空")
    private String clazz;

    /**
     * 单据时间
     */
    @NotNull(message = "单据时间不能为空")
    private Date time;

    /**
     * 方向[0:出|1:入]
     */
    @NotNull(message = "方向不能为空")
    @Pattern(regexp = "^[01]$", message = "方向只能为0或1")
    private Integer direction;

    /**
     * 金额
     */
    @NotNull(message = "金额不能为空")
    private BigDecimal money;
}

