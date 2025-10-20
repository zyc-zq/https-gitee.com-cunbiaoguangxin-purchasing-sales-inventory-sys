package com.zeroone.star.project.dto.j3.purchase;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * @Author: 斗气化码
 * @CreateTime: 2025-10-20
 * @Description: 采购退货单导出简单报表参数
 * @Version: 1.0
 */
@Data
@ApiModel("采购退货单导出简单报表参数")
public class SimplePurchaseReturnFormExportDTO {
    @ApiModelProperty(value = "供应商", example = "小米")
    private String supplier;
    @ApiModelProperty(value = "单据日期", example = "2025-01-01")
    private Date time;
    @ApiModelProperty(value = "单据编号", example = "XM001")
    private String number;
    @ApiModelProperty(value = "单据金额", example = "3999.00")
    private double total;
    @ApiModelProperty(value = "实际金额", example = "3599.00")
    private double actual;
    @ApiModelProperty(value = "实收金额", example = "3299.00")
    private double money;
    @ApiModelProperty(value = "结算账户", example = "支付宝")
    private String account;
    @ApiModelProperty(value = "关联人员", example = "张三")
    private String people;
    @ApiModelProperty(value = "物流信息", example = "1234567890")
    private String logistics;
    @ApiModelProperty(value = "备注信息", example = "批量导入")
    private String data;
}
