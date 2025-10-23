package com.zeroone.star.project.entity.j7;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.math.BigDecimal;
import java.util.Date;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 转账单
 * @TableName allot
 */
@TableName(value ="allot")
@Data
@ApiModel("转账单")
public class Allot {
    /**
     * 
     */
    @TableId
    @ApiModelProperty("id")
    private String id;

    /**
     * 所属组织
     */
    @ApiModelProperty("所属组织")
    private String frame;

    /**
     * 单据时间
     */
    @ApiModelProperty("单据时间")
    private Date time;

    /**
     * 单据编号
     */
    @ApiModelProperty("单据编号")
    private String number;

    /**
     * 单据金额
     */
    @ApiModelProperty("单据金额")
    private BigDecimal total;

    /**
     * 关联人员
     */
    @ApiModelProperty("关联人员")
    private String people;

    /**
     * 单据附件
     */
    @ApiModelProperty("单据附件")
    private String file;

    /**
     * 备注信息
     */
    @ApiModelProperty("备注信息")
    private String data;

    /**
     * 扩展信息
     */
    @ApiModelProperty("扩展信息")
    private String more;

    /**
     * 审核状态[0:未审核|1:已审核]
     */
    @ApiModelProperty("审核状态[0:未审核|1:已审核]")
    private Integer examine;

    /**
     * 制单人
     */
    @ApiModelProperty("制单人")
    private String user;
}