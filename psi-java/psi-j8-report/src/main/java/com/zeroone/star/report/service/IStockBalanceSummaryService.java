package com.zeroone.star.report.service;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j8.report.ProductStockDTO;
import com.zeroone.star.project.query.j8.report.ProductStockBalanceQuery;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.report.entity.StockBalanceSummary;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * VIEW 服务类
 * </p>
 *
 * @author fy
 * @since 2025-10-26
 */
public interface IStockBalanceSummaryService extends IService<StockBalanceSummary> {

    /**
     * <p>
     * VIEW 服务类
     * </p>
     *查询数据
     * @author fy
     * @since 2025-10-26
     */
    PageDTO<ProductStockDTO> getProductStocksByCondition(ProductStockBalanceQuery queryDTO);
}
