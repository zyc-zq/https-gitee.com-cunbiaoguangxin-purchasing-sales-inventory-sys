package com.zeroone.star.project.query.j5.salessummaryreport;

import com.zeroone.star.project.query.PageQuery;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@ApiModel("销售汇总表查询参数")
public class SalesSummaryQuery extends PageQuery {
    @ApiModelProperty(value = "商品名称",example = "小刀")
    private String productName;

    @ApiModelProperty(value = "仓库名称",example = "a仓")
    private String warehouseName;

    @ApiModelProperty(value = "开始时间",example = "2025-10-21")
    private LocalDateTime startDate;

    @ApiModelProperty(value = "结束时间",example = "2025-10-25")
    private LocalDateTime endDate;

    @ApiModelProperty(value = "分组维度：product-商品，customer-客户，user-用户，employee-人员",example = "user")
    private String groupBy;
}
