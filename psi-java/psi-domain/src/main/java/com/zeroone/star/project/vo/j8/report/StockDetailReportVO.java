package com.zeroone.star.project.vo.j8.report;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ApiModel(description = "收发明细报表视图对象")
public class StockDetailReportVO {
    @ApiModelProperty(value = "单据类型", example = "采购订单", required = false)
    private String type;           // 单据类型

    @ApiModelProperty(value = "所属组织", example = "供应商A", required = false)
    private String classs;          // 所属组织（对应数据库中的 class 字段）, 对应数据库中的 class 字段

    @ApiModelProperty(value = "往来单位", example = "张三", required = false)
    private String info;           // 往来单位（对应数据库中的 info 字段）

    @ApiModelProperty(value = "单据时间", example = "2023-01-01", required = false)
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private String timeStr;        // 单据时间（格式化后的字符串）

    @ApiModelProperty(value = "单据编号", example = "PO2023001", required = false)
    private String pid;            // 单据编号（对应数据库中的 pid 字段）

    @ApiModelProperty(value = "商品名称", example = "iPhone 15", required = false)
    private String goods;          // 商品名称

    @ApiModelProperty(value = "辅助属性", example = "红色,128GB", required = false)
    private String attr;           // 辅助属性

    @ApiModelProperty(value = "仓库", example = "北京仓", required = false)
    private String warehouse;      // 仓库

    @ApiModelProperty(value = "单位", example = "个", required = false)
    private String unit = "个";    // 单位（可从基础数量或单价推断，如"件"、"箱"等）???

    @ApiModelProperty(value = "入库成本", example = "999.99", required = false)
    private BigDecimal price;        // 入库成本（单位成本）

    @ApiModelProperty(value = "入库数量", example = "10.00", required = false)
    private BigDecimal nums;       // 入库数量（基础数量）

    @ApiModelProperty(value = "入库总成本", example = "9999.90", required = false)
    private BigDecimal bct;        // 入库总成本（基础成本）

    @ApiModelProperty(value = "出库成本", example = "899.99", required = false)
    private BigDecimal outUct;     // 出库成本

    @ApiModelProperty(value = "出库数量", example = "5.00", required = false)
    private BigDecimal outNums;    // 出库数量

    @ApiModelProperty(value = "出库总成本", example = "4499.95", required = false)
    private BigDecimal outBct;     // 出库总成本 = 出库成本 / 出库数量

    @ApiModelProperty(value = "汇总成本", example = "5499.95", required = false)
    private BigDecimal totalBct;   // 汇总成本

    @ApiModelProperty(value = "汇总数量", example = "5.00", required = false)
    private BigDecimal totalNums;  // 汇总数量

    @ApiModelProperty(value = "汇总总成本", example = "5499.95", required = false)
    private BigDecimal totalCost;  // 汇总总成本

    // getter 和 setter 方法
}
