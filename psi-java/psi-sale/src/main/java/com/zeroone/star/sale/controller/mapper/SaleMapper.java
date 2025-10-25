package com.zeroone.star.sale.controller.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zeroone.star.sale.controller.entity.SaleDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface SaleMapper extends BaseMapper<SaleDO> {
    void deleteBatchWithDetails(List<String> ids);

    Integer updateCheck(List<String> ids , boolean check);

    Integer updateExamine(List<String> ids, boolean examine);
}
