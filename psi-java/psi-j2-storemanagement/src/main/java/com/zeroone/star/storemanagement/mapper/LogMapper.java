package com.zeroone.star.storemanagement.mapper;

import com.zeroone.star.storemanagement.entity.LogDO;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface LogMapper  {

    @Select("select max(id) from log")
    Integer getMaxId();

    @Insert("insert into log (id, time, user, info) VALUE (#{id},#{time},#{user},#{info})")
    void insert(LogDO log);

    void insertBatch(List<LogDO> logList);
}
