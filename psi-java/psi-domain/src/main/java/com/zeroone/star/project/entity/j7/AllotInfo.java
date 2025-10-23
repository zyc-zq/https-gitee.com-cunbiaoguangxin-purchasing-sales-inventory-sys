package com.zeroone.star.project.entity.j7;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.math.BigDecimal;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 转账单详情
 * @TableName allot_info
 */
@TableName(value ="allot_info")
@Data
@ApiModel("转账单详情")
public class AllotInfo {
    /**
     * 
     */
    @TableId
    @ApiModelProperty("唯一主键")
    private String id;

    /**
     * 所属ID
     */
    @ApiModelProperty("所属ID")
    private String pid;

    /**
     * 转出账户
     */
    @ApiModelProperty("转出账户")
    private String account;

    /**
     * 转入账户
     */
    @ApiModelProperty("转入账户")
    private String tat;

    /**
     * 结算金额
     */
    @ApiModelProperty("结算金额")
    private BigDecimal money;

    /**
     * 结算号
     */
    @ApiModelProperty("结算号")
    private String settle;

    /**
     * 备注信息
     */
    @ApiModelProperty("备注信息")
    private String data;
}