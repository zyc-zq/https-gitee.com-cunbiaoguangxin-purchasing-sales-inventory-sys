package com.zeroone.star.storemanagement.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zeroone.star.project.dto.j2.store.BatchDetailDTO;
import com.zeroone.star.project.query.j2.store.BatchDetailQuery;
import com.zeroone.star.storemanagement.entity.BatchDO;
import com.zeroone.star.storemanagement.entity.BatchInfoDO;
import org.apache.ibatis.annotations.*;

/**
 * @BelongsProject: psi-java
 * @BelongsPackage: com.zeroone.star.storemanagement.mapper
 * @Author: 高
 * @CreateTime: 2025-10-24 20:18
 * @Description: 批次查询数据访问层
 * @Version: 1.0
 */
@Mapper
public interface BatchMapper extends BaseMapper<BatchDO> {
    @Select("select id,room,warehouse,goods,number,FROM_UNIXTIME(time/1000) as time,nums from is_batch where room=#{room} and number=#{batch}")
    BatchDO getByRoomAndNumber(String room, String batch);
    @Insert("insert into is_batch (id,room,warehouse,goods,number,time,nums) value (#{id},#{room},#{warehouse},#{goods},#{number},UNIX_TIMESTAMP(#{time}),#{nums})")
    int insert(BatchDO batchDO);
    @Update("update is_batch set room=#{room},warehouse=#{warehouse},goods=#{goods},number=#{number},time=UNIX_TIMESTAMP(#{time}),nums=#{nums} where id=#{id}")
    int updateById(BatchDO batchDO);
}
