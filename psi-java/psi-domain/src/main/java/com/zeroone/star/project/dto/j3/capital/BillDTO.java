package com.zeroone.star.project.dto.j3.capital;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
* @Author: 小王
* @description: 核销单详情参数
* @create: 2025-10-19
* @Version: 1.0
**/
@Data
@ApiModel("核销单详情参数")
public class BillDTO {
    @ApiModelProperty(value = "id",example = "0")
    private String id;

    @ApiModelProperty(value = "所属组织",example = "01")
    private String frame;

    @ApiModelProperty(value = "客户",example = "李华")
    private String customer;

    @ApiModelProperty(value = "供应商",example = "李虎")
    private String supplier;

    @ApiModelProperty(value = "单据时间")
    private LocalDateTime time;

    @ApiModelProperty(value = "单据编号")
    private String number;

    @ApiModelProperty(value = "核销类型")
    private Short type;

    @ApiModelProperty(value = "总核金额")
    private Double pmy;

    @ApiModelProperty(value = "总销金额")
    private Double smp;

    @ApiModelProperty(value = "关联人员")
    private String people;

    @ApiModelProperty(value = "单据附件")
    private String file;

    @ApiModelProperty(value = "备注信息")
    private String data;

    @ApiModelProperty(value = "扩展信息")
    private String more;

    @ApiModelProperty(value = "审核状态",example = "0")
    private Short examine;

    @ApiModelProperty(value = "制单人")
    private String user;


}
