package com.zeroone.star.project.dto.j5.procurementreport;

import com.zeroone.star.project.query.PageQuery;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 采购订单跟踪表对象
 * @author yu
 * @date 2025/10/18
 */
@Data
@ApiModel("采购订单跟踪表数据对象")
public class PurchaseOrderTrackingFormDTO {

    @ApiModelProperty(value = "所属组织", example = "公司")
    private String frame;
    @ApiModelProperty(value = "供应商", example = "公司")
    private String supplier;
    @ApiModelProperty(value = "单据时间", example = "2025-10-01")
    private String time;
    @ApiModelProperty(value = "单据编号", example = "100001")
    private String number;
    @ApiModelProperty(value = "商品名称", example = "衬衫")
    private String goods;
    @ApiModelProperty(value = "辅助属性", example = "XL")
    private String attr;
    @ApiModelProperty(value = "仓库", example = "1号仓库")
    private String warehouse;
    @ApiModelProperty(value = "单位", example = "件")
    private String unit;
    @ApiModelProperty(value = "单价", example = "2")
    private String price;
    @ApiModelProperty(value = "数量", example = "1000")
    private int nums;
    @ApiModelProperty(value = "金额", example = "2000.00")
    private BigDecimal total;
    @ApiModelProperty(value = "入库状态", example = "0",allowableValues = "0,1,2,3")
    private int state;
    @ApiModelProperty(value = "未入库数量", example = "2000")
    private int unstockedQuantity;
    @ApiModelProperty(value = "未入库金额", example = "2000.00")
    private BigDecimal unstockedAmount;
    @ApiModelProperty(value = "到货日期", example = "2025-10-31")
    private String arrival;

}
