package com.zeroone.star.project.dto.j3.purchase;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

/**
 * @Author 唐怀瑟
 * @Data 2025/10/19 16:16
 * @PackageName: com.zeroone.star.project.dto.j3.purchase
 * @CLASSNAME: PurchaseOrderListDTO
 * @Description: 获取采购订单列表
 * @Version 1.0
 */

@Data
@ApiModel("采购订单列表数据对象")
public class PurchaseOrderListDTO {
    @ApiModelProperty(value = "商品名称", example = "小刀")
    private String goods;
    @ApiModelProperty(value = "所属组织", example = "默认组织")
    private String frame;
    @ApiModelProperty(value = "单据编号", example = "CGDD2510191455258")
    private String number;
    @ApiModelProperty(value = "供应商", example = "郑州东方之花医药股份有限公司")
    private String supplier;
    @ApiModelProperty(value = "关联人员", example = "jack")
    private String people;
    @ApiModelProperty(value = "单据时间", example = "2025-10-18")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private String documentTime;
    @ApiModelProperty(value = "到货日期", example = "2025-10-19")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private String arrivalTime;
    @ApiModelProperty(value = "制单人", example = "管理员")
    private String user;
    @ApiModelProperty(value = "审核状态", example = "已审核")
    private String examine;
    @ApiModelProperty(value = "入库状态", example = "已入库")
    private String state;
    @ApiModelProperty(value = "备注信息", example = "略")
    private String data;
    @ApiModelProperty(value = "单据金额", example = "10000")
    private String total;
    @ApiModelProperty(value = "实际金额", example = "10000")
    private String actual;
}
