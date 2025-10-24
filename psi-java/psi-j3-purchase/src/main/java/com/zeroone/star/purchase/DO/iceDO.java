package com.zeroone.star.purchase.DO;

import java.math.BigDecimal;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * <p>
 * 其它收入单的 do
 * </p>
 *
 * @author 景旭
 * @since 2025-10-24
 */
@Data
@TableName("ice")
@ApiModel(value="Ice对象", description="其它收入单")
public class iceDO {

    @TableId(value = "id", type = IdType.AUTO)
    private String id;

    @ApiModelProperty(value = "所属组织")
    @TableField("frame")
    private String frame;

    @ApiModelProperty(value = "客户")
    @TableField("customer")
    private String customer;

    @ApiModelProperty(value = "单据时间")
    @TableField("time")
    private LocalDateTime time;

    @ApiModelProperty(value = "单据编号")
    @TableField("number")
    private String number;

    @ApiModelProperty(value = "单据金额")
    @TableField("total")
    private BigDecimal total;

    @ApiModelProperty(value = "实际金额")
    @TableField("actual")
    private BigDecimal actual;

    @ApiModelProperty(value = "实收金额")
    @TableField("money")
    private BigDecimal money;

    @ApiModelProperty(value = "结算账户")
    @TableField("account")
    private String account;

    @ApiModelProperty(value = "关联人员")
    @TableField("people")
    private String people;

    @ApiModelProperty(value = "单据附件")
    @TableField("file")
    private String file;

    @ApiModelProperty(value = "备注信息")
    @TableField("data")
    private String data;

    @ApiModelProperty(value = "扩展信息")
    @TableField("more")
    private String more;

    @ApiModelProperty(value = "审核状态[0:未审核|1:已审核]")
    @TableField("examine")
    private Boolean examine;

    @ApiModelProperty(value = "核销状态[0:未核销|1:部分核销|2:已核销]")
    @TableField("nucleus")
    private Boolean nucleus;

    @ApiModelProperty(value = "制单人")
    @TableField("user")
    private String user;

}
