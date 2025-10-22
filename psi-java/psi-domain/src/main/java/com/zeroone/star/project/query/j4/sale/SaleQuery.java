package com.zeroone.star.project.query.j4.sale;

import com.zeroone.star.project.query.PageQuery;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 * 描述：销售单查询参数
 * </p>
 * <p>版权：&copy;01星球</p>
 * <p>地址：01星球总部</p>
 * @author 阿伟学长
 * @version 1.0.0
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@ApiModel("销售单查询参数")
public class SaleQuery extends PageQuery {
    @ApiModelProperty(value = "销售单id", example = "1")
    private String id;

    @ApiModelProperty(value = "所属组织", example = "01星球")
    private String frame;

    @ApiModelProperty(value = "客户", example = "张三")
    private String customer;

    @ApiModelProperty(value = "单据时间", example = "2020-01-01")
    private LocalDateTime time;

    @ApiModelProperty(value = "单据编号", example = "XS202301010001")
    private String number;

    @ApiModelProperty(value = "单据金额", example = "3600.00")
    private BigDecimal total;

    @ApiModelProperty(value = "实际金额", example = "3500.00")
    private BigDecimal actual;

    @ApiModelProperty(value = "关联人员", example = "李四")
    private String people;

    @ApiModelProperty(value = "审核状态[0:未审核|1:已审核]", example = "1")
    private Integer examine;

    @ApiModelProperty(value = "核销状态[0:未核销|1:部分核销|2:已核销]", example = "1")
    private Integer nucleus;

    @ApiModelProperty(value = "制单人", example = "王五")
    private String user;
}