package com.zeroone.star.project.dto.j5.fundreport;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.apache.poi.hpsf.Decimal;

/**
 * 往来单位欠款表查询类
 * @author 言语
 * @date 2025/10/20
 */
@Data
@ApiModel("往来单位欠款表查询参数")
public class UnitArrearsReportDTO {

    @ApiModelProperty(value = "供应商", example = "工厂")
    private String supplier;
    @ApiModelProperty(value = "单位名称",example = "工厂")
    private String name;
    @ApiModelProperty(value = "单位编号",example = "1000001")
    private String number;
    @ApiModelProperty(value = "应收款余额",example = "0")
    private Decimal balanceCol;
    @ApiModelProperty(value = "应付款余额",example = "0")
    private Decimal balancePay;
    @ApiModelProperty(value = "备注信息" , example = "暂无")
    private String data;

}
