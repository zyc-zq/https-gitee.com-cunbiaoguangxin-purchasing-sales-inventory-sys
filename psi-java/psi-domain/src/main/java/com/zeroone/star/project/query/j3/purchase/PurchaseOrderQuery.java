package com.zeroone.star.project.query.j3.purchase;

import com.zeroone.star.project.query.PageQuery;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

/**
 * @Author 唐怀瑟
 * @Data 2025/10/19 16:21
 * @PackageName: com.zeroone.star.project.query.j3.purchase
 * @CLASSNAME: PurchaseOrderQuery
 * @Description: 采购订单查询
 * @Version 1.0
 */

@Data
@ApiModel("采购订单查询参数")
public class PurchaseOrderQuery extends PageQuery {
    @ApiModelProperty(value = "商品名称", example = "小刀")
    private String name;
    @ApiModelProperty(value = "单据编号", example = "CGDD2510191455258")
    private String number;
    @ApiModelProperty(value = "供应商", example = "郑州东方之花医药股份有限公司")
    private String supplier;
    @ApiModelProperty(value = "关联人员", example = "jack")
    private String people;
    @ApiModelProperty(value = "单据开始时间", example = "2025-10-18")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private String documentStartTime;
    @ApiModelProperty(value = "单据结束时间", example = "2025-10-19")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private String documentEndTime;
    @ApiModelProperty(value = "到货开始时间", example = "2025-10-18")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private String arrivalStartTime;
    @ApiModelProperty(value = "到货结束时间", example = "2025-10-19")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private String arrivalEndTime;
    @ApiModelProperty(value = "制单人", example = "管理员")
    private String user;
    @ApiModelProperty(value = "审核状态", example = "已审核")
    private String examine;
    @ApiModelProperty(value = "入库状态", example = "已入库")
    private String state;
    @ApiModelProperty(value = "备注信息", example = "略")
    private String data;
}
