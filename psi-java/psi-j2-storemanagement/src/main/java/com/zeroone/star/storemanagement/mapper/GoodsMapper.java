package com.zeroone.star.storemanagement.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zeroone.star.storemanagement.entity.GoodsDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;


@Mapper
public interface GoodsMapper extends BaseMapper<GoodsDO> {
    @Select("select * from is_goods where id = #{id}")
    GoodsDO selectById(String id);
}
