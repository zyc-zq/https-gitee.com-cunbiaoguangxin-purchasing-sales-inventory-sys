package com.zeroone.star.project.dto.j3.purchase;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @ClassName: RevisePurchaseDTO
 * @Description: 修改采购单
 * @Author: 平生
 * @Date: 2025/10/20 22:57
 */
@Data
@ApiModel("修改采购单参数")
public class RevisePurchaseDTO {
    @ApiModelProperty(value = "商品id",example = "1")
    private String Id;

    @ApiModelProperty(value = "关联单据|BOR",example = "SO、PO等字符串")
    private String source;

    @ApiModelProperty(value = "所属组织",example = "0或者其他")
    private String frame;

    @ApiModelProperty(value = "供应商",example = "xxx公司")
    private String supplier;

    @ApiModelProperty(value = "单据时间",example = "2015-01-05")
    private LocalDateTime time;

    @ApiModelProperty(value = "单据编号",example = "CGD2510202227267")
    private String number;

    @ApiModelProperty(value = "单据金额",example = "1999.99")
    private BigDecimal total;

    @ApiModelProperty(value = "实际金额",example = "1999.99")
    private BigDecimal actual;

    @ApiModelProperty(value = "实付金额",example = "1999.99")
    private BigDecimal money;

    @ApiModelProperty(value = "单据费用",example = "1999.99")
    private BigDecimal cost;

    @ApiModelProperty(value = "结算账户",example = "xxxxx")
    private String account;

    @ApiModelProperty(value = "关联人员",example = "王二")
    private String people;

    @ApiModelProperty(value = "物流信息",example = "xxxxx（物流单号）")
    private String logistics;

    @ApiModelProperty(value = "单据附件",example = "上传的文件")
    private String file;

    @ApiModelProperty(value = "备注信息",example = "xxxxx（可以为空）")
    private String data;

    @ApiModelProperty(value = "扩展信息",example = "xxxxx（可以为空）")
    private String more;

    @ApiModelProperty(value = "审核状态[0:未审核|1:已审核]",example = "0或1")
    private Boolean examine;

    @ApiModelProperty(value = "核销状态[0:未核销|1:部分核销|2:已核销]",example = "0、1、2")
    private Byte nucleus;






}
