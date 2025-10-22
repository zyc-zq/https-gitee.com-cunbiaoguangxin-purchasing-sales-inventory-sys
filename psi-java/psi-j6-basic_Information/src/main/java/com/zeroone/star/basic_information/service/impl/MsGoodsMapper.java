package com.zeroone.star.basic_information.service.impl;

import com.zeroone.star.basic_information.entity.Goods;
import com.zeroone.star.project.dto.j6.basic_information.product_management.GoodsDTO;
import org.mapstruct.Mapper;

/**
 * @author chupeiqing
 * @version 1.0
 * @date:
 */
@Mapper(componentModel = "spring")
public interface MsGoodsMapper {
    /**
     * DTO转实体
     * @param dto 商品DTO
     * @return 商品实体
     */
    Goods goodsDtoToGoods(GoodsDTO dto);

    /**
     * 实体转DTO
     * @param entity 商品实体
     * @return 商品DTO
     */
    GoodsDTO goodsToGoodsDto(Goods entity);

}
