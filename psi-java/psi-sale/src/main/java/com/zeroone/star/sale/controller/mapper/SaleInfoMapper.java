package com.zeroone.star.sale.controller.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zeroone.star.sale.controller.entity.SaleInfoDO;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface SaleInfoMapper extends BaseMapper<SaleInfoDO> {
    void insertBatch(List<SaleInfoDO> details);

    @Delete("delete from sell_info where pid = #{saleId}")
    void deleteBatchByPid(String saleId);
}
