package com.zeroone.star.moneytransfer.mapper;

import com.zeroone.star.moneytransfer.entity.Allot;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * <p>
 * 转账单 Mapper 接口
 * </p>
 *
 * @author hh
 * @since 2025-10-23
 */
@Mapper
public interface AllotMapper extends BaseMapper<Allot> {
    //映射所属组织--allot.frame==frame.id
    @Select("select f.name from allot a join frame f on #{frame}=f.id")
    String getFrameName( Allot allot);
}
