package com.zeroone.star.capital.DO;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @Author: 小王
 * @description: 收款单实体
 * @create: 2025-10-24
 * @Version: 1.0
 **/
@Data
@ApiModel("收款单实体")
public class imyDO {
    @ApiModelProperty(value = "客户", example = "客户甲")
    private String customer;

    @ApiModelProperty(value = "备注信息", example = "备注内容示例")
    private String data;

    @ApiModelProperty(value = "审核状态[0:未审核|1:已审核]", example = "0")
    private Integer examine;

    @ApiModelProperty(value = "单据附件", example = "附件路径/xxx.txt")
    private String file;

    @ApiModelProperty(value = "所属组织", example = "销售部")
    private String frame;

    @ApiModelProperty(value = "id", example = "ID2025001")
    private String id;

    @ApiModelProperty(value = "扩展信息", example = "扩展内容详情")
    private String more;

    @ApiModelProperty(value = "核销状态[0:未核销|1:部分核销|2:已核销]", example = "2")
    private Integer nucleus;

    @ApiModelProperty(value = "单据编号", example = "DOC2025001")
    private String number;

    @ApiModelProperty(value = "关联人员", example = "张三")
    private String people;

    @ApiModelProperty(value = "单据时间", example = "2025-10-24T10:30:00")
    private LocalDateTime time;

    @ApiModelProperty(value = "单据金额", example = "10000.0000")
    private Double total;

    @ApiModelProperty(value = "制单人", example = "李四")
    private String user;
}
