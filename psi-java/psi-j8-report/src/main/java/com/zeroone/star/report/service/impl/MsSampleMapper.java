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

}
























