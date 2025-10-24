package com.zeroone.star.capital.DO;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @Author: 小王
 * @description: 付款单实体
 * @create: 2025-10-24
 * @Version: 1.0
 **/
@Data
@ApiModel("付款单实体")
public class omyDO {
    @ApiModelProperty(value = "备注信息", example = "订单备注")
    private String data;

    @ApiModelProperty(value = "审核状态[0:未审核|1:已审核]", example = "0")
    private Integer examine;

    @ApiModelProperty(value = "单据附件", example = "附件路径/order.txt")
    private String file;

    @ApiModelProperty(value = "所属组织", example = "采购部")
    private String frame;

    @ApiModelProperty(value = "主键ID", example = "ORD2025001")
    private String id;

    @ApiModelProperty(value = "扩展信息", example = "额外扩展内容")
    private String more;

    @ApiModelProperty(value = "核销状态[0:未核销|1:部分核销|2:已核销]", example = "2")
    private Integer nucleus;

    @ApiModelProperty(value = "单据编号", example = "ORDNO2025001")
    private String number;

    @ApiModelProperty(value = "关联人员", example = "王五")
    private String people;

    @ApiModelProperty(value = "供应商", example = "XX供应商公司")
    private String supplier;

    @ApiModelProperty(value = "单据时间", example = "2025-10-24T14:30:00")
    private LocalDateTime time;

    @ApiModelProperty(value = "单据金额", example = "5000.0000")
    private Double total;

    @ApiModelProperty(value = "制单人", example = "赵六")
    private String user;
}
