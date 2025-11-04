package com.zeroone.star.purchase.mapper;

import com.zeroone.star.purchase.DO.BreDO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

/**
 * <p>
 * 采购退货单 Mapper 接口
 * </p>
 *
 * @author 小夏
 * @since 2025-10-27
 */
@Mapper
public interface BreMapper extends BaseMapper<BreDO> {

    @Update("update bre set `check` = 1 where id = #{id}")
    void checkOut( @Param("id") String id);

    @Update("update bre set `check` = 0 where id = #{id}")
    void notCheckOut(@Param("id") String id);

}
