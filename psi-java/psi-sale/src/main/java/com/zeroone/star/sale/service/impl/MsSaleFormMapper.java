package com.zeroone.star.sale.service.impl;

import com.zeroone.star.project.dto.j4.sale.SaleExportDTO;
import com.zeroone.star.project.dto.j4.sale.SaleExportDetailDTO;
import com.zeroone.star.project.dto.j4.sale.SaleImportDTO;
import com.zeroone.star.project.dto.j4.sale.SaleInfoDTO;
import com.zeroone.star.sale.entity.SellInfo;
import com.zeroone.star.sale.entity.sale;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface MsSaleFormMapper {
    /**
     * 映射导出dto
     */
    SaleExportDTO toExportDTO(sale sale);
    /**
     * 映射导出详情dto
     */
    SaleExportDetailDTO toExportdetailDTO(SellInfo detail);

    /**
     * 导入数据对象到实体对象
     * @param
     * @return
     */
    sale toEntity(SaleImportDTO dto);
    /**
     * 导入数据对象到实体对象
     * @param
     * @return
     */
    SellInfo todetailEntity(SaleInfoDTO dto);
}
