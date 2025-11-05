package com.zeroone.star.report.service;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j8.report.ProductStockBalanceDTO;
import com.zeroone.star.project.dto.j8.report.ProductStockDTO;
import com.zeroone.star.project.query.j8.report.ProductStockBalanceQuery;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.report.entity.ProductStockBalanceView;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * VIEW 服务类
 * </p>
 *
 * @author fy
 * @since 2025-11-03
 */
public interface IProductStockBalanceViewService extends IService<ProductStockBalanceView> {
    PageDTO<ProductStockBalanceDTO> getProductStocksByCondition(ProductStockBalanceQuery queryDTO);

}
