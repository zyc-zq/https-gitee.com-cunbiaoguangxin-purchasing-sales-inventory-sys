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

/**
 *
 * autor：fy
 */
@Mapper(componentModel = "spring")
public interface MsSampleMapper {
    /**
     * 映射DTO
     *
     * @param entity 实体
     * @return DTO
     */
    //  ProductStockDTO ToProductStockDTO(StockBalanceSummary entity);

    /**
     * 映射实体
     *
     * @param dto SampleAddDTO
     * @return 实体
     */
    //  StockBalanceSummary addDtoToSample(ProductStockDTO dto);




    /**
     * DO 转换为 DTO 的核心方法
     */
/*
    @Mapping(source = "商品名称", target = "productName")  // 商品名称 → productName
    @Mapping(source = "商品编号", target = "productCode")  // 商品编号 → productCode
    @Mapping(source = "规格型号", target = "specification")// 规格型号 → specification
    @Mapping(source = "单位", target = "unit")            // 单位 → unit
    @Mapping(source = "仓库", target= "warehouses", qualifiedByName = "parseWarehouseStr")  // 仓库字符串 → 仓库列表
    @Mapping(source = "仓库库存数量", target = "quantity",qualifiedByName = "bigDecimalToInteger")
    @Mapping(source = "仓库存成本", target = "cost",qualifiedByName = "bigDecimalToInteger")
    @Mapping(source = "仓库总成本", target = "totalCosts",qualifiedByName = "bigDecimalToInteger")
    @Mapping(source = "汇总数量", target = "totalQuantity", qualifiedByName = "bigDecimalToInteger") // 汇总数量 → totalQuantity
    @Mapping(source = "汇总成本", target = "totalCost")    // 汇总成本 → totalCost
    @Mapping(source = "汇总总成本", target = "overallTotalCost") // 汇总总成本 → overallTotalCost
    ProductStockDTO doToDto(StockBalanceSummary stockDO);
*/



    MsSampleMapper INSTANCE = Mappers.getMapper(MsSampleMapper.class);


    // 基础字段映射
    @Mapping(source = "商品名称", target = "productName")
    @Mapping(source = "商品编号", target = "productCode")
    @Mapping(source = "规格型号", target = "specification")
    @Mapping(source = "单位", target = "unit")
  @Mapping(source = "仓库", target = "warehouses" /*, qualifiedByName = "parseWarehouseString"*/)


   @Mapping(source = "仓库库存数量", target = "quantity"/*, qualifiedByName = "BigDecimalToInteger"*/)
   @Mapping(source = "仓库存成本", target = "cost" /*,qualifiedByName = "costToWarehouse"*/)
    @Mapping(source = "仓库总成本", target = "talCost"/*, qualifiedByName = "totalCostToWarehouse"*/)
    @Mapping(source = "汇总数量", target = "totalQuantity"/*, qualifiedByName = "bigDecimalToInteger"*/)
    @Mapping(source = "汇总成本", target = "totalCost")
    @Mapping(source = "汇总总成本", target = "overallTotalCost")
    ProductStockDTO toDTO(StockBalanceSummary stockDO);





/*

    @Mapping(source = "productCode", target = "productCode")
    @Mapping(source = "specification", target = "specification")
    @Mapping(source = "unit", target = "unit")

    @Mapping(source = "warehouseName", target = "warehouses" )
    @Mapping(source = "warehouseStockQty", target = "quantity" )
    @Mapping(source = "warehouseStockCost", target = "cost")

    @Mapping(source = "warehouseTotalCost", target = "talCost")
    @Mapping(source = "totalStockQty", target = "totalQuantity", qualifiedByName = "bigDecimalToInteger")
    @Mapping(source = "totalStockCost", target = "totalCost")

    @Mapping(source = " totalCost", target = "overallTotalCost")
    @Mapping(source = "productName", target = "productName")
    @Mapping(source = "queryDate", target = "queryDate")

    @Mapping(source = "productUniqueId", target = "unique")
    @Mapping(source = "warehouseId", target = "warehouseInfo" , qualifiedByName = "parseWarehouseString")
    ProductStockBalanceDTO doToDTO(ProductStockBalanceView finalStockDO);
*/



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
    /*@Named("parseWarehouseString") // 与@Mapping的qualifiedByName对应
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
    }*/








}
























