package com.zeroone.star.report.service.impl;

import com.zeroone.star.project.dto.j8.report.ProductStockBalanceDTO;
import com.zeroone.star.project.dto.j8.report.ProductStockDTO;
import com.zeroone.star.report.entity.ProductStockBalanceView;
import com.zeroone.star.report.entity.StockBalanceSummary;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
@Mapper(componentModel = "spring")
public interface StockBalanceMapper {
    MsSampleMapper INSTANCE = Mappers.getMapper(MsSampleMapper.class);




    @Mapping(source = "productCode", target = "productCode")
    @Mapping(source = "specification", target = "specification")
    @Mapping(source = "unit", target = "unit")

    @Mapping(source = "warehouseName", target = "warehouses" )
    @Mapping(source = "warehouseStockQty", target = "quantity" )
    @Mapping(source = "warehouseStockCost", target = "cost")

    @Mapping(source = "warehouseTotalCost", target = "talCost")
    @Mapping(source = "totalStockQty", target = "totalQuantity"/*, qualifiedByName = "bigDecimalToInteger"*/)
    @Mapping(source = "totalStockCost", target = "totalCost")

    @Mapping(source = " totalCost", target = "overallTotalCost")
    @Mapping(source = "productName", target = "productName")
    @Mapping(source = "queryDate", target = "queryDate")

    @Mapping(source = "productUniqueId", target = "unique")
    @Mapping(source = "warehouseId", target = "warehouseInfo" , qualifiedByName = "parseWarehouseString")
    ProductStockBalanceDTO doToDTO(ProductStockBalanceView finalStockDO);




    /**
     * 转换 BigDecimal 到 Integer（处理仓库数量和总数量）
     */
    @Named("bigDecimalToInteger")
    default Integer bigDecimalToInteger(BigDecimal value) {
        if (value == null) {
            return null;
        }
        return value.intValue(); // 假设 DO 中数值为整数，避免精度问题
    }



    // 新增：仓库字符串转List的方法
    @Named("parseWarehouseString") // 与@Mapping的qualifiedByName对应
    default List<String> parseWarehouseString(String warehouseStr) {
        //处理空值：若输入为null或空字符串，返回空List（避免NPE）
        if (warehouseStr == null || warehouseStr.trim().isEmpty()) {
            return new ArrayList<>();// 返回空列表（JDK8+可用，低版本用new ArrayList<>()）
        }
        // 按逗号分割字符串，过滤空元素（如"1号仓库,,2号仓库"会过滤掉空值）
        return Arrays.stream(warehouseStr.split(","))
                .map(String::trim) // 去除前后空格
                .filter(s -> !s.isEmpty()) // 过滤空字符串
                .collect(Collectors.toList());
    }

}
