package com.zeroone.star.project.dto.j3.purchase;


import io.swagger.annotations.Api;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @Author: 小王
 * @description: 采购订单参数列表
 * @create: 2025-10-21
 * @Version: 1.0
 **/
@Data
@ApiModel("采购订单参数列表")
public class BorDTO {
    @ApiModelProperty(value = "id",example = "0")
    private String id;

    @ApiModelProperty(value = "source")
    private String source;

    @ApiModelProperty(value = "所属组织",example = "01")
    private String frame;

    @ApiModelProperty(value = "供应商",example = "李虎")
    private String supplier;

    @ApiModelProperty(value = "单据时间")
    private LocalDateTime time;

    @ApiModelProperty(value = "单据编号")
    private String number;

    @ApiModelProperty(value = "单据金额")
    private Double total;

    @ApiModelProperty(value = "实际金额")
    private Double actual;

    @ApiModelProperty(value = "关联人员")
    private String people;

    @ApiModelProperty(value = "到货时间")
    private LocalDateTime arrival;

    @ApiModelProperty(value = "物流信息")
    private String logistics;

    @ApiModelProperty(value = "单据信息")
    private String file;

    @ApiModelProperty(value = "备注信息")
    private String data;

    @ApiModelProperty(value = "扩展信息")
    private String more;

    @ApiModelProperty(value = "审核状态",example = "0")
    private Short examine;

    @ApiModelProperty(value = "入库状态",example = "0")
    private Short status;

    @ApiModelProperty(value = "制单人")
    private String user;

}
