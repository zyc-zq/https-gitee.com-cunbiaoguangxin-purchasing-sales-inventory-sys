package com.zeroone.star.project.query.j3.purchase;

import com.zeroone.star.project.query.PageQuery;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @Author xiaoliu
 * @Date 2025/10/19 14:27
 * @PackageName:com.zeroone.star.project.query.j3.purchase
 * @ClassName: PurchaseReturnQuery
 * @Description: 采购退货单查询参数对象
 * @Version 1.0
 */
@Data
@ApiModel(description = "采购退货单查询参数")
@NoArgsConstructor
@AllArgsConstructor
public class PurchaseReturnQuery extends PageQuery {

    @ApiModelProperty(value = "商品名称",example = "小刀")
    private String name;

    @ApiModelProperty(value = "单据编号",example = "2025101900001")
    private String number;

    @ApiModelProperty(value = "供应商id",example = "12")
    private Long supplier;

    @ApiModelProperty(value = "关联人员id",example = "123")
    private Long people;

    @ApiModelProperty(value = "单据开始日期",example = "2024-10-19")
    private String timeStart;

    @ApiModelProperty(value = "单据结束日期",example = "2024-10-19")
    private String timeEnd;

    @ApiModelProperty(value = "到货开始日期",example = "2024-10-19")
    private String arrivalTimeStart;

    @ApiModelProperty(value = "到货结束日期",example = "2024-10-19")
    private String arrivalTimeEnd;

    @ApiModelProperty(value = "制单人id",example = "1")
    private Long user;

    @ApiModelProperty(value = "审核状态",example = "1")
    private Integer examine;

    @ApiModelProperty(value = "入库状态",example = "1")
    private Long examineUser;

    @ApiModelProperty(value = "备注信息",example = "小米供应")
    private String data;

}
