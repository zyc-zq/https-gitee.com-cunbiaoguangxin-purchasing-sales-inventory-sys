package com.zeroone.star.finance.mapper.otherexpense;

import com.zeroone.star.finance.entity.OceSimpleViewDO;
import com.zeroone.star.project.query.j8.finance.othexpense.OtherExpenseQuery;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface OceSimpleViewMapper {
    List<OceSimpleViewDO> selectByCondition(@Param("q") OtherExpenseQuery query);

    long countByCondition(@Param("q") OtherExpenseQuery query);

    List<OceSimpleViewDO> selectByIds(@Param("ids") List<String> ids);
}
