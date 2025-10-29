package com.zeroone.star.finance.mapper.otherexpense;

import com.zeroone.star.finance.entity.OceInfoViewDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface OceInfoViewMapper {
    List<OceInfoViewDO> selectByPid(@Param("pid") String pid);
}
