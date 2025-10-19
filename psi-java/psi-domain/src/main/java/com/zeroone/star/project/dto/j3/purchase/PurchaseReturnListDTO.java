package com.zeroone.star.project.dto.j3.purchase;

import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.util.List;

/**
 * @Author xiaoliu
 * @Date 2025/10/19 13:47
 * @PackageName:com.zeroone.star.project.dto.j3.purchase
 * @ClassName: PurchaseReturnDTO
 * @Description: 采购退货单查询数据对象
 * @Version 1.0
 */
@ApiModel("采购退货单DTO")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PurchaseReturnListDTO {

    /**
     * 所属组织
     */
    @ApiModelProperty(value = "所属组织",example = "默认组织")
    private Long frame;

    /**
     * 供应商
     */
    @ApiModelProperty(value = "供应商",example = "小米")
    private Long supplier;

    /**
     * 单据时间：转为时间戳存储到数据库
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
     * 核销金额
     */
    @ApiModelProperty(value = "核销金额",example = "小刀")
    private BigDecimal verificationMoney;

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
     * 审核状态[0:未审核|1:已审核]
     */
    @ApiModelProperty(value = "审核状态",example = "1")
    private Integer examine;

    /**
     * 核销状态[0:未核销|1:部分核销|2:已核销]
     */
    @ApiModelProperty(value = "核销状态",example = "1")
    private Integer nucleus;

    /**
     * 费用状态[0:未结算|1:部分结算|2:已结算|3:无需结算]
     */
    @ApiModelProperty(value = "费用状态",example = "1")
    private Integer cse;

    /**
     * 发票状态[0:未开票|1:部分开票|2:已开票|3:无需开具]
     */
    @ApiModelProperty(value = "发票状态",example = "1")
    private Integer invoice;

    /**
     * 核对状态[0:未核对|1:已核对]
     */
    @ApiModelProperty(value = "核对状态",example = "1")
    private Integer check;

    /**
     * 制单人id
     */
    @ApiModelProperty(value = "制单人",example = "123")
    private Integer user;

    /**
     * 备注信息
     */
    @ApiModelProperty(value = "备注信息",example = "已处理")
    private String data;


}
