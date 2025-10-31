package com.zeroone.star.report.service.impl;

import com.zeroone.star.project.dto.j8.report.ProductStockDTO;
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


   @Mapping(source = "仓库库存数量", target = "quantity" /*qualifiedByName = "BigDecimalToInteger"*/)
   @Mapping(source = "仓库存成本", target = "cost"/* qualifiedByName = "costToWarehouse"*/)
    @Mapping(source = "仓库总成本", target = "talCost" /*qualifiedByName = "totalCostToWarehouse"*/)
    @Mapping(source = "汇总数量", target = "totalQuantity", qualifiedByName = "bigDecimalToInteger")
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


    // 新增：仓库字符串转List的方法
   /* @Named("parseWarehouseString") // 与@Mapping的qualifiedByName对应
    default List<String> parseWarehouseString(String warehouseStr) {
       //处理空值：若输入为null或空字符串，返回空List（避免NPE）
        if (warehouseStr == null || warehouseStr.trim().isEmpty()) {
            return List.of(); // 返回空列表（JDK8+可用，低版本用new ArrayList<>()）
        }
        // 按逗号分割字符串，过滤空元素（如"1号仓库,,2号仓库"会过滤掉空值）
        return Arrays.stream(warehouseStr.split(","))
                .map(String::trim) // 去除前后空格
                .filter(s -> !s.isEmpty()) // 过滤空字符串
                .collect(Collectors.toList());
    }*/













    /**
     * 解析仓库字符串（逗号分隔）转换为仓库列表
     */
    /*@Named("parseWarehouseString")
    default List<WarehouseDTO> parseWarehouseString(String warehouseString) {
        if (warehouseString == null || warehouseString.trim().isEmpty()) {
            return new ArrayList<>();
        }

        String[] warehouseNames = warehouseString.split(",");
        List<WarehouseDTO> warehouseList = new ArrayList<>();

        for (int i = 0; i < warehouseNames.length; i++) {
            String warehouseName = warehouseNames[i].trim();


            //BigDecimal talCost = builder.build().getTalCost();
            //BigDecimal quantity = builder.build().getQuantity();


            if (!warehouseName.isEmpty()) {
                // 步骤1：初始化构建器
                WarehouseDTO.WarehouseDTOBuilder builder = WarehouseDTO.builder()
                        .warehouseNo(i + 1)  // 从1开始编号
                        .warehouseName(warehouseName)
                         .cost(BigDecimal.ZERO)//BigDecimal.ZERO
                        .talCost(BigDecimal.ZERO)
                        .quantity(BigDecimal.ZERO);
                // 步骤2：处理BigDecimal属性（避免空指针，显式初始化）
                BigDecimal cost = builder.build().getTalCost();
                BigDecimal talCost = builder.build().getTalCost();
                BigDecimal quantity = builder.build().getQuantity();


                // 若有业务逻辑获取这些值，可在此替换为实际逻辑，例如：
                // cost = 业务方法获取的cost值;

                // 步骤3：设置剩余属性并构建
                WarehouseDTO warehouse = builder
                        .cost(cost)
                        .talCost(talCost)
                        .quantity(quantity)
                        .build();

                warehouseList.add(warehouse);





                *//*WarehouseDTO warehouse = WarehouseDTO.builder()
                        .warehouseNo(i + 1) // 从1开始编号
                        .warehouseName(warehouseName)
                        .cost(warehouse.getCost())//BigDecimal.ZERO
                        .talCost(warehouse.getTalCost())
                        .quantity(warehouse.getQuantity())
                       // .cost(getWarehouseCost(warehouseName)) // 根据仓库名称获取成本
                       // .quantity(getWarehouseQuantity(warehouseName)) // 根据仓库名称获取数量
                       // .talCost(calculateTotalCost(warehouseName)) // 计算仓库总成本
                        // 注意：这里需要根据业务逻辑设置cost, quantity, totalCost等字段
                        .build();
                warehouseList.add(warehouse);*//*
            }
        }

        return warehouseList;
    }
*/




/*

    @Named("parseWarehouseString")
    default List<WarehouseDTO> parseWarehouseString(String warehouseStr) {
        List<WarehouseDTO> result = new ArrayList<>();
        if (warehouseStr == null || warehouseStr.trim().isEmpty()) {
            return result; // 空字符串返回空列表
        }

        // 按分号分割多个仓库
        String[] warehouseArray = warehouseStr.split(";");
        for (String warehouseInfo : warehouseArray) {
            // 按逗号分割单个仓库的属性
            String[] properties = warehouseInfo.split(",");
            // 校验属性长度是否符合预期（4个属性：编号、成本、数量、总成本）
            if (properties.length != 4) {
                // 可根据业务需求处理异常格式（如跳过、抛异常等）
                continue;
            }

            // 转换为WarehouseDTO对象
            WarehouseDTO dto = new WarehouseDTO();
            try {
                dto.setWarehouseNo(Integer.parseInt(properties[0].trim())); // 仓库编号
                dto.setCost(Integer.parseInt(properties[1].trim()));       // 成本
                dto.setQuantity(Integer.parseInt(properties[2].trim()));   // 数量
                dto.setTalCost(Integer.parseInt(properties[3].trim()));  // 总成本
                result.add(dto);
            } catch (NumberFormatException e) {
                // 处理数字转换失败的情况（如跳过无效数据）
                continue;
            }
        }
        return result;
    }
*/
















   /* *//**
     * 自定义转换：DO的“仓库”字符串（如"1号仓库"）转换为DTO的Warehouse列表
     * 说明：假设DO的“仓库”字段存储单个仓库名称，这里解析为单元素列表
     *//*
    @Named("parseWarehouseStr")
    default List<ProductStockDTO.WarehouseDTO> parseWarehouseStr(String warehouseStr) {
        List<ProductStockDTO.Warehousedto> warehouses = new ArrayList<>();
        if (warehouseStr != null && !warehouseStr.isEmpty()) {
            ProductStockDTO.Warehouse warehouse = new ProductStockDTO.Warehouse();
            // 提取仓库编号（如“1号仓库” → 1）
            String warehouseNo = warehouseStr.replaceAll("[^0-9]", ""); // 保留数字
            warehouse.setWarehouseNo(warehouseNo.isEmpty() ? null : Integer.parseInt(warehouseNo));
            warehouses.add(warehouse); // 添加到列表
        }
        return warehouses;
    }*/

    /**
     * 自定义转换：BigDecimal（如仓库库存数量、汇总数量）转Integer
     */
   /* @Named("bigDecimalToInteger")
    default Integer bigDecimalToInteger(BigDecimal value) {
        return value != null ? value.intValue() : null; // 非空则转换，否则返回null
    }*/

    /**
     * 补充映射：DO的“仓库库存数量”映射到DTO中Warehouse的quantity
     * 说明：通过@Mapping的target属性直接指定嵌套对象的属性
     */
   /* @Mapping(source = "仓库库存数量", target = "warehouses[0].quantity", qualifiedByName = "bigDecimalToInteger")
    default void mapWarehouseQuantity(StockBalanceSummary stockDO, ProductStockDTO dto) {
        // 方法体无需实现，MapStruct会自动调用上述转换逻辑
    }*/

    /**
     * 补充映射：DO的“仓库存成本”映射到DTO中Warehouse的cost
     */
   /* @Mapping(source = "仓库存成本", target = "warehouses[0].cost")
    default void mapWarehouseCost(StockBalanceSummary stockDO, ProductStockDTO dto) {
        // 方法体无需实现，MapStruct会自动映射
    }*/

    /**
     * 补充映射：DO的“仓库总成本”映射到DTO中Warehouse的totalCost
     */
  /*  @Mapping(source = "仓库总成本", target = "warehouses[0].totalCost")
    default void mapWarehouseTotalCost(StockBalanceSummary stockDO, ProductStockDTO dto) {
        // 方法体无需实现，MapStruct会自动映射
    }*/




































}
























