package com.zeroone.star.project.dto.j3.purchase;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

/**
 * @Author xiaoliu
 * @Date 2025/10/19 16:48
 * @PackageName:com.zeroone.star.project.dto.j3.purchase
 * @ClassName: PurchaseReturnAddDTO
 * @Description: 新增采购退货单DTO
 * @Version 1.0
 */
@ApiModel("新增采购退货单DTO")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PurchaseReturnAddDTO {

    /**
     * 供应商
     */
    @ApiModelProperty(value = "供应商",example = "小米")
    private Long supplier;

    /**
     * 单据日期：转为时间戳存储到数据库
     */
    @ApiModelProperty(value = "单据时间",example = "2025-10-19")
    private Long time;

    /**
     * 单据编号
     */
    @ApiModelProperty(value = "单据编号",example = "CGTHD2510191431538")
    private String number;

    /**
     * 单据金额
     */
    @ApiModelProperty(value = "单据金额",example = "100")
    private BigDecimal total;

    /**
     * 实际金额
     */
    @ApiModelProperty(value = "实际金额",example = "100")
    private BigDecimal actual;

    /**
     * 实收金额
     */
    @ApiModelProperty(value = "实收金额",example = "100")
    private BigDecimal money;

    /**
     * 单据费用
     */
    @ApiModelProperty(value = "单据费用",example = "100")
    private BigDecimal cost;

    /**
     * 结算账户
     */
    @ApiModelProperty(value = "结算账户",example = "四川账户")
    private Long account;

    /**
     * 关联人员id
     */
    @ApiModelProperty(value = "关联人员",example = "123")
    private Long people;

    /**
     * 物流信息
     */
    @ApiModelProperty(value = "物流信息",example = "123123123123")
    private String logistics;

    /**
     * 单据附件
     */
    @ApiModelProperty(value = "单据附件",example = "http://localhost:8080/file.word")
    private String file;

    /**
     * 备注信息
     */
    @ApiModelProperty(value = "备注信息",example = "已处理")
    private String data;

    /**
     * 采购退货详细列表：PurchaseReturnDetailDTO
     */
    @ApiModelProperty(value = "采购退货详细列表",example = "PurchaseReturnDetailDTO")
    private List<PurchaseReturnDetailDTO> details;

}
