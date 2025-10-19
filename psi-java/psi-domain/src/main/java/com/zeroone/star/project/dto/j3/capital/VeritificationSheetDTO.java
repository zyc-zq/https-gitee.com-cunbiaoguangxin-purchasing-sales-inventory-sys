package com.zeroone.star.project.dto.j3.capital;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * @Author: a
 * @CreateTime: 2025-10-18
 * @Description: 资金管理-核销单DTO
 * @Version: 1.0
 */
@Data
@ApiModel("核销单DTO")
public class VeritificationSheetDTO {

    /**
     * 核销单id
     */
    @ApiModelProperty(value = "核销单id")
    private String id;

    /**
     * 所属组织
     */
    @ApiModelProperty(value = "所属组织")
    private String frame;

    /**
     * 客户
     */
    @ApiModelProperty(value = "客户")
    private String customer;

    /**
     * 供应商
     */
    @ApiModelProperty(value = "供应商")
    private String supplier;

    /**
     * 单据时间
     */
    @ApiModelProperty(value = "单据时间")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date time;

    /**
     * 单据编号
     */
    @ApiModelProperty(value = "单据编号")
    private String number;

    /**
     * 核销类型[0:预收冲应收|1:预付冲应付|2:应收冲应付|3:销退冲应收]
     */
    @ApiModelProperty(value = "核销类型[0:预收冲应收|1:预付冲应付|2:应收冲应付|3:销退冲应收]")
    private Integer type;

    /**
     * 总核金额
     */
    @ApiModelProperty(value = "总核金额")
    private BigDecimal pmy;

    /**
     * 总销金额
     */
    @ApiModelProperty(value = "总销金额")
    private BigDecimal smp;

    /**
     * 关联人员
     */
    @ApiModelProperty(value = "关联人员")
    private String people;

    /**
     * 单据附件
     */
    @ApiModelProperty(value = "单据附件")
    private String file;

    /**
     * 备注信息
     */
    @ApiModelProperty(value = "备注信息")
    private String data;

    /**
     * 扩展信息
     */
    @ApiModelProperty(value = "扩展信息")
    private String more;

    /**
     * 审核状态[0:未审核|1:已审核]
     */
    @ApiModelProperty(value = "审核状态[0:未审核|1:已审核]")
    private Integer examine;

    /**
     * 制单人
     */
    @ApiModelProperty(value = "制单人")
    private String user;

    /**
     * 核销单详情
     */
    @ApiModelProperty(value = "核销单详情")
    private List<VeritificationSheetDetailDTO> detail;
}
