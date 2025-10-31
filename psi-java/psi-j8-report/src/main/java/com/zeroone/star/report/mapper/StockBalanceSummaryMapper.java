package com.zeroone.star.report.mapper;

import com.zeroone.star.project.dto.j8.report.ProductStockDTO;
import com.zeroone.star.report.entity.StockBalanceSummary;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * <p>
 * VIEW Mapper 接口
 * </p>
 *
 * @author fy
 * @since 2025-10-26
 */
@Mapper
public interface StockBalanceSummaryMapper extends BaseMapper<StockBalanceSummary> {
    /*
    * 获取库存余额表
    *
    * */
    public List<ProductStockDTO> getProductStocks();

}
