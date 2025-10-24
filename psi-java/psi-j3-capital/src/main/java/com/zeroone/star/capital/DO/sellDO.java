package com.zeroone.star.capital.DO;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @Author: 小王
 * @description: 销售单实体
 * @create: 2025-10-24
 * @Version: 1.0
 **/
@Data
@ApiModel("销售单实体")
public class sellDO {
    @ApiModelProperty(value = "结算账户", example = "工行尾号1234")
    private String account;

    @ApiModelProperty(value = "实际金额", example = "20000.5000")
    private Double actual;

    @ApiModelProperty(value = "核对状态[0:未核对|1:已核对]", example = "1")
    private Integer check;

    @ApiModelProperty(value = "单据费用", example = "500.0000")
    private Double cost;

    @ApiModelProperty(value = "费用状态[0:未结算|1:部分结算|2:已结算|3:无需结算]", example = "2")
    private Integer cse;

    @ApiModelProperty(value = "客户", example = "XX贸易公司")
    private String customer;

    @ApiModelProperty(value = "备注信息", example = "此单据为季度结算")
    private String data;

    @ApiModelProperty(value = "审核状态[0:未审核|1:已审核]", example = "1")
    private Integer examine;

    @ApiModelProperty(value = "单据附件", example = "结算单扫描件.pdf")
    private String file;

    @ApiModelProperty(value = "所属组织", example = "结算中心")
    private String frame;

    @ApiModelProperty(value = "id", example = "ACC20251024001")
    private String id;

    @ApiModelProperty(value = "发票状态[0:未开票|1:部分开票|2:已开票|3:无需开票]", example = "2")
    private Integer invoice;

    @ApiModelProperty(value = "物流信息", example = "顺丰速运 单号SF123456789")
    private String logistics;

    @ApiModelProperty(value = "实收金额", example = "19500.0000")
    private Double money;

    @ApiModelProperty(value = "扩展信息", example = "含服务费100元")
    private String more;

    @ApiModelProperty(value = "核销状态[0:未核销|1:部分核销|2:已核销]", example = "2")
    private Integer nucleus;

    @ApiModelProperty(value = "单据编号", example = "INV20251024001")
    private String number;

    @ApiModelProperty(value = "关联人员", example = "财务李四")
    private String people;

    @ApiModelProperty(value = "关联单据|SOR", example = "SOR20251020001")
    private String source;

    @ApiModelProperty(value = "单据时间", example = "2025-10-24T09:30:00")
    private LocalDateTime time;

    @ApiModelProperty(value = "单据金额", example = "20000.0000")
    private Double total;

    @ApiModelProperty(value = "制单人", example = "财务张三")
    private String user;
}
