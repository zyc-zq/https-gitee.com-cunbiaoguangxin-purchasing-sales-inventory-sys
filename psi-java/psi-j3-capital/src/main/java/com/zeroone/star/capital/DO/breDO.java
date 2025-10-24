package com.zeroone.star.capital.DO;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @Author: 小王
 * @description: 采购退货单实体
 * @create: 2025-10-24
 * @Version: 1.0
 **/
@Data
@ApiModel("采购退货单实体")
public class breDO {
    @ApiModelProperty(value = "结算账户", example = "建行XX支行")
    private String account;

    @ApiModelProperty(value = "实际金额", example = "30000.2500")
    private Double actual;

    @ApiModelProperty(value = "核对状态[0:未核对|1:已核对]", example = "1")
    private Integer check;

    @ApiModelProperty(value = "单据费用", example = "200.0000")
    private Double cost;

    @ApiModelProperty(value = "费用状态[0:未结算|1:部分结算|2:已结算|3:无需结算]", example = "2")
    private Integer cse;

    @ApiModelProperty(value = "备注信息", example = "此单据为年度结算")
    private String data;

    @ApiModelProperty(value = "审核状态[0:未审核|1:已审核]", example = "1")
    private Integer examine;

    @ApiModelProperty(value = "单据附件", example = "费用明细.pdf")
    private String file;

    @ApiModelProperty(value = "所属组织", example = "财务部")
    private String frame;

    @ApiModelProperty(value = "主键ID", example = "SET20251025001")
    private String id;

    @ApiModelProperty(value = "发票状态[0:未开票|1:部分开票|2:已开票|3:无需开具]", example = "2")
    private Integer invoice;

    @ApiModelProperty(value = "物流信息", example = "中通快递 单号ZT987654321")
    private String logistics;

    @ApiModelProperty(value = "实收金额", example = "29800.0000")
    private Double money;

    @ApiModelProperty(value = "扩展信息", example = "含加急费50元")
    private String more;

    @ApiModelProperty(value = "核销状态[0:未核销|1:部分核销|2:已核销]", example = "2")
    private Integer nucleus;

    @ApiModelProperty(value = "单据编号", example = "SETNO20251025001")
    private String number;

    @ApiModelProperty(value = "关联人员", example = "财务王五")
    private String people;

    @ApiModelProperty(value = "关联单据|BUY", example = "BUY20251020001")
    private String source;

    @ApiModelProperty(value = "供应商", example = "XX供应有限公司")
    private String supplier;

    @ApiModelProperty(value = "单据时间", example = "2025-10-25T10:00:00")
    private LocalDateTime time;

    @ApiModelProperty(value = "单据金额", example = "30000.0000")
    private Double total;

    @ApiModelProperty(value = "制单人", example = "财务赵六")
    private String user;

}
