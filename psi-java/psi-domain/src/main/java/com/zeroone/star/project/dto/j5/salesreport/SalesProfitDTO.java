package com.zeroone.star.project.dto.j5.salesreport;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.apache.poi.hpsf.Decimal;

/**
 * 销售利润表查询类
 * @author 言语
 * @date 2025/10/20
 */
@Data
@ApiModel("销售利润表查询参数")
public class SalesProfitDTO {

    @ApiModelProperty(value = "单据类型")
    private String type;
    @ApiModelProperty(value = "所属组织",example = "工厂")
    private int frame;
    @ApiModelProperty(value = "客户",example = "李四")
    private int customer;
    @ApiModelProperty(value = "单据时间",example = "2025-10-01")
    private String time;
    @ApiModelProperty(value = "单据编号", example = "100001")
    private String number;
    @ApiModelProperty(value = "单据金额",example = "0")
    private Decimal total;
    @ApiModelProperty(value = "优惠金额",example = "0")
    private Decimal discount;
    @ApiModelProperty(value = "实际金额",example = "0")
    private Decimal actual;
    @ApiModelProperty(value = "成本",example = "2.0000")
    private Decimal buy;
    @ApiModelProperty(value = "毛利润",example = "0")
    private Decimal grossProfit;
    @ApiModelProperty(value = "毛利率",example = "0")
    private int grossProfitMargin;
    @ApiModelProperty(value = "单据费用",example = "0")
    private Decimal cost;
    @ApiModelProperty(value = "净利润",example = "0")
    private Decimal netProfit;
    @ApiModelProperty(value = "净利率",example = "0")
    private int netProfitMargin;
    @ApiModelProperty(value = "核销金额",example = "0")
    private Decimal money;
    @ApiModelProperty(value = "核销状态",example = "1")
    private int nucleus;
    @ApiModelProperty(value = "制单人",example = "101")
    private int user;
    @ApiModelProperty(value = "关联人员",example = "101")
    private int people;
    @ApiModelProperty(value = "备注信息" , example = "暂无")
    private String data;


}
