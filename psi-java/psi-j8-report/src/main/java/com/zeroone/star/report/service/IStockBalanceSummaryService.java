package com.zeroone.star.report.service;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j8.report.ProductStockDTO;
import com.zeroone.star.project.j8.report.StockBalanceReportApis;
import com.zeroone.star.project.query.j8.report.ProductStockBalanceQuery;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.report.entity.StockBalanceSummary;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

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


    /**
     * excel
     * 获取所有产品库存信息
     * @return 产品库存DTO列表
     *
     */
    List<ProductStockDTO> getProductStocks();

    /**
     * csv
     * 获取所有产品库存信息
     * @return 产品库存DTO列表
     *
     */
    StockBalanceReportApis exportProductStocksToCsv();

}
