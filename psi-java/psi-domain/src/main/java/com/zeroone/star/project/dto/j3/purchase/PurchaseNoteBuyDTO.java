package com.zeroone.star.project.dto.j3.purchase;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 采购单主表数据传输对象（对应is_buy表）
 * @author: TWTW
 * @date: 2025/10/24
 */
@Data
@ApiModel(description = "采购单主表数据传输对象（对应is_buy表）")
public class PurchaseNoteBuyDTO {

    @ApiModelProperty(value = "关联单据|BOR(用这个来确定是否为采购订单传来非零表示生成而来的)", required = true, example = "0")
    private Integer source;

    @ApiModelProperty(value = "所属组织", required = true, example = "0")
    private Integer frame;

    @ApiModelProperty(value = "供应商ID", required = true, example = "1")
    private Integer supplier;

    @ApiModelProperty(value = "单据时间（时间戳，由LocalDateTime转换而来）", required = true, example = "1761187200")
    private Integer time;

    @ApiModelProperty(value = "单据编号", required = true, example = "CGD2510231529348")
    private String number;

    @ApiModelProperty(value = "单据金额", required = true, example = "2.0000")
    private BigDecimal total;

    @ApiModelProperty(value = "实际金额", required = true, example = "2.0000")
    private BigDecimal actual;

    @ApiModelProperty(value = "实付金额", required = true, example = "2.0000")
    private BigDecimal money;

    @ApiModelProperty(value = "单据费用", required = true, example = "0.0000")
    private BigDecimal cost;

    @ApiModelProperty(value = "结算账户ID", example = "1")
    private Integer account;

    @ApiModelProperty(value = "关联人员ID", example = "1")
    private Integer people;

    @ApiModelProperty(value = "备注信息", example = "传入是的采购备注")
    private String data;

    @ApiModelProperty(value = "审核状态[0:未审核|1:已审核]", required = true, example = "0")
    private Integer examine;

    @ApiModelProperty(value = "核对状态[0:未核对|1:已核对]", required = true, example = "0")
    private Integer check;

    @ApiModelProperty(value = "物流信息（JSON字符串）", required = false, example = "sf12345")
    private String logistics;

    @ApiModelProperty(value = "扩展信息（JSON字符串）", required = false, example = "{}")
    private String more;

    @ApiModelProperty(value = "单据附件", required = false , example = "http://localhost:8080/file.word")
    private String file;

    @ApiModelProperty(value = "核销状态[0:未核销|1:部分核销|2:已核销]", required = false, example = "0")
    private Integer nucleus;

    @ApiModelProperty(value = "费用状态[0:未结算|1:部分结算|2:已结算|3:无需结算]", required = false, example = "0")
    private Integer cse;

    @ApiModelProperty(value = "发票状态[0:未开票|1:部分开票|2:已开票|3:无需开具]", required = false, example = "0")
    private Integer invoice;

    @ApiModelProperty(value = "制单人", required = true, example = "0")
    private Integer user;
}