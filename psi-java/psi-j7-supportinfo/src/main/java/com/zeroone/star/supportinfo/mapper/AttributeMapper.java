package com.zeroone.star.supportinfo.mapper;

import com.zeroone.star.supportinfo.entity.Attribute;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zeroone.star.supportinfo.entity.AttributeInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * <p>
 * 辅助属性[基础] Mapper 接口
 * </p>
 *
 * @author hh
 * @since 2025-10-24
 */
@Mapper
public interface AttributeMapper extends BaseMapper<Attribute> {
    @Select("SELECT id, name FROM attribute_info WHERE pid = #{pid}")
    List<AttributeInfo> selectContentByPid(@Param("pid") String pid);
}
