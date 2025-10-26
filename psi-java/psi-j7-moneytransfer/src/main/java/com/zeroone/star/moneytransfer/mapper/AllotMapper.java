package com.zeroone.star.moneytransfer.mapper;

import com.zeroone.star.moneytransfer.entity.Allot;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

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
    @Select("select name from frame where id=#{frame}")
    String getFrameName( Allot allot);

    @Select("select name from user where id=#{user}")
    String getUserName(Allot allot);

    @Select("select name from people where id=#{people}")
    String getPeopleName(Allot allot);

    @Select("select name from people")
   List<String> getPeopleList();

    String insertBackId(Allot allot);
}
