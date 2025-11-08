package com.zeroone.star.project.dto.j8.report;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.zeroone.star.project.components.easyexcel.ListConverter;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.EmptyStackException;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ApiModel("商品库存余额表用于查询")
public class ProductStockBalanceDTO {
    /**
     * 商品库存数据传输对象
     */
    @ExcelProperty(value = "余额ID")
    @ExcelIgnore
    @ApiModelProperty(value = "余额表id", example="1")
    private String id;    // 商品名称


    @ExcelProperty(value = "商品名称")
    @ApiModelProperty(value = "商品名称", example="小刀")
    private String productName;    // 商品名称


    @ExcelProperty(value = "商品编号")
    @ApiModelProperty(value ="商品编号",example="01")
    private String productCode;    // 商品编号

    @ExcelProperty(value = "规格型号")
    @ApiModelProperty(value ="规格型号",example="DJ-0001")
    private String specification;  // 规格型号

    @ExcelProperty(value = "单位")
    @ApiModelProperty(value ="单位",example="个/件")
    private String unit;           // 单位

    @ExcelProperty(value = "仓库")
    @ApiModelProperty(value = "仓库列表",example="1号仓库，2号仓库，3号仓库")
    /*   @ExcelProperty(value = "仓库", converter = ListConverter.class)*/
    private String warehouses;
    //   private String warehouses;


    @ExcelProperty(value = "仓库成本")
    @ApiModelProperty(value = "仓库成本", example = "10")
    private BigDecimal cost;



    @ExcelProperty(value = "仓库数量")
    @ApiModelProperty(value = "仓库数量", example = "300")
    private BigDecimal quantity;


    @ExcelProperty(value = "仓库总成本")
    @ApiModelProperty(value = "仓库总成本", example = "3000")
    private BigDecimal talCost;



    // 汇总相关字段
    // 目标列名："总成本"
    @ExcelProperty(value = "总成本")
    @ApiModelProperty(value ="总成本",example="30")
    private BigDecimal totalCost;   // 总成本

    @ExcelProperty(value = "总数量")
    @ApiModelProperty(value ="总数量",example="500")
    private BigDecimal totalQuantity;  // 总数量


    @ExcelProperty(value = "总总成本")
    @ApiModelProperty(value ="总总成本",example="7000")
    private BigDecimal overallTotalCost; // 总总成本


    @ExcelProperty(value = "汇总")
    @ApiModelProperty(value ="汇总")
    private String unique; // 总总成本



    // 仓库信息
    @ApiModelProperty(value = "仓库信息",example="仓库id")
    @ExcelProperty(converter = ListConverter.class)
    @ExcelIgnore
    private List warehouseInfo;
    // 查询日期
    @ApiModelProperty(value = "查询日期",example="2025-10-17")
    @ExcelIgnore
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDateTime queryDate;

}
