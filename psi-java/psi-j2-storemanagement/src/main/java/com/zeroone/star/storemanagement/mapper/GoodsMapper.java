package com.zeroone.star.storemanagement.mapper;

import com.zeroone.star.storemanagement.entity.GoodsDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface GoodsMapper {
    @Select("SELECT * FROM goods WHERE id = #{goodId}")
    GoodsDO selectGoodsById(Integer goodId);
}
