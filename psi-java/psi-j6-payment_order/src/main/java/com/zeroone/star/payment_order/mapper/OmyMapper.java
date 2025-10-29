package com.zeroone.star.payment_order.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zeroone.star.project.entity.j6.payment_order.OmyDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 付款单Mapper接口
 */
@Mapper
//继承了BaseMapper就不用写xml了
public interface OmyMapper extends BaseMapper<OmyDO> {
}