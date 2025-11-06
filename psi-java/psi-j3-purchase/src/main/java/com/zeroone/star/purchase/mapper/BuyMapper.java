package com.zeroone.star.purchase.mapper;

import com.zeroone.star.purchase.DO.BuyDO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 * 采购单 Mapper 接口
 * </p>
 *
 * @author 小夏
 * @since 2025-10-27
 */
@Mapper
public interface BuyMapper extends BaseMapper<BuyDO> {
     int updateByPurchaseId(BuyDO buyDO);
     int updateCheckById(@Param("id") String id, @Param("status") Integer status);

}
