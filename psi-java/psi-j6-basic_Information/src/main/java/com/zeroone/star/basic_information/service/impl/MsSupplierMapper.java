package com.zeroone.star.basic_information.service.impl;

import com.zeroone.star.basic_information.entity.Supplier;
import com.zeroone.star.project.dto.j6.basic_information.supplier_management.SupplierAddDTO;
import com.zeroone.star.project.dto.j6.basic_information.supplier_management.SupplierDTO;
import org.mapstruct.Mapper;

/**
 * @author 趣味生煎
 * @version 1.0
 * 描述：供应商对应MapStruct映射接口
 */
@Mapper(componentModel = "spring")
public interface MsSupplierMapper {

    /**
     * 映射DTO
     * @param entity 实体
     * @return DTO
     */
    SupplierDTO supplierToSupplierDto(Supplier entity);

    /**
     * 映射实体
     * @param dto SupplierAddDTO
     * @return 实体
     */
    Supplier addDtoToSupplier(SupplierAddDTO dto);

    /**
     * 映射实体
     * @param dto SupplierDTO
     * @return 实体
     */
    Supplier supplierDtoToSupplier(SupplierDTO dto);

}
