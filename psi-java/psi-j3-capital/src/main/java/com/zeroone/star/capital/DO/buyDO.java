package com.zeroone.star.capital.DO;


import com.alibaba.nacos.shaded.org.checkerframework.checker.units.qual.A;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @Author: 小王
 * @description: 采购单实体
 * @create: 2025-10-24
 * @Version: 1.0
 **/
@Data
@ApiModel("采购单实体")
public class buyDO {
    @ApiModelProperty(value = "结算账户", example = "农行XX支行")
    private String account;

    @ApiModelProperty(value = "实际金额", example = "50000.5000")
    private Double actual;

    @ApiModelProperty(value = "核对状态[0:未核对|1:已核对]", example = "1")
    private Integer check;

    @ApiModelProperty(value = "单据费用", example = "400.0000")
    private Double cost;

    @ApiModelProperty(value = "费用状态[0:未结算|1:部分结算|2:已结算|3:无需结算]", example = "2")
    private Integer cse;

    @ApiModelProperty(value = "备注信息", example = "此单据为采购结算")
    private String data;

    @ApiModelProperty(value = "审核状态[0:未审核|1:已审核]", example = "1")
    private Integer examine;

    @ApiModelProperty(value = "单据附件", example = "采购合同扫描件.pdf")
    private String file;

    @ApiModelProperty(value = "所属组织", example = "采购部")
    private String frame;

    @ApiModelProperty(value = "主键ID", example = "BOR20251027001")
    private String id;

    @ApiModelProperty(value = "发票状态[0:未开票|1:部分开票|2:已开票|3:无需开具]", example = "2")
    private Integer invoice;

    @ApiModelProperty(value = "物流信息", example = "韵达快递 单号YD456789012")
    private String logistics;

    @ApiModelProperty(value = "实付金额", example = "49600.0000")
    private Double money;

    @ApiModelProperty(value = "扩展信息", example = "含运费补贴100元")
    private String more;

    @ApiModelProperty(value = "核销状态[0:未核销|1:部分核销|2:已核销]", example = "2")
    private Integer nucleus;

    @ApiModelProperty(value = "单据编号", example = "BORNO20251027001")
    private String number;

    @ApiModelProperty(value = "关联人员", example = "采购张三")
    private String people;

    @ApiModelProperty(value = "关联单据|BOR", example = "BOR20251022001")
    private String source;

    @ApiModelProperty(value = "供应商", example = "XX供应集团")
    private String supplier;

    @ApiModelProperty(value = "单据时间", example = "2025-10-27T12:00:00")
    private LocalDateTime time;

    @ApiModelProperty(value = "单据金额", example = "50000.0000")
    private Double total;

    @ApiModelProperty(value = "制单人", example = "采购李四")
    private String user;
}
