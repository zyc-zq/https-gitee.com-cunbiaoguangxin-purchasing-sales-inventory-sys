package com.zeroone.star.payment_order.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zeroone.star.project.entity.j6.payment_order.OmyInfoDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;


/**
 * 付款单详情Mapper接口
 */
@Mapper
public interface OmyInfoMapper extends BaseMapper<OmyInfoDO> {
    // 根据pid查询详情列表
    List<OmyInfoDO> selectByPid(String pid);
}