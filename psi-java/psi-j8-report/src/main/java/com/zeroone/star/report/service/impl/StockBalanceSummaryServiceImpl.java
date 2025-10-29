package com.zeroone.star.report.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j8.report.ProductStockDTO;
import com.zeroone.star.project.query.j8.report.ProductStockBalanceQuery;
import com.zeroone.star.report.entity.StockBalanceSummary;
import com.zeroone.star.report.mapper.StockBalanceSummaryMapper;
import com.zeroone.star.report.service.IStockBalanceSummaryService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * <p>
 * VIEW 服务实现类
 * </p>
 *
 * @author fy
 * @since 2025-10-26
 */
@Service
public class StockBalanceSummaryServiceImpl extends ServiceImpl<StockBalanceSummaryMapper, StockBalanceSummary> implements IStockBalanceSummaryService {
    @Resource
    MsSampleMapper ms;
    @Override
    public PageDTO<ProductStockDTO> getProductStocksByCondition(ProductStockBalanceQuery queryDTO) {
        // 构建分页查询对象
        Page<StockBalanceSummary> page = new Page<>(queryDTO.getPageIndex(), queryDTO.getPageSize());
        // 构建查询条件对象
        QueryWrapper<StockBalanceSummary> queryWrapper = new QueryWrapper<>();
       // queryWrapper.orderBy(true, false, "IFNULL(`update_time`,`create_time`)");
       // queryWrapper.orderBy(true, false, "id");
        // 分页查询
        Page<StockBalanceSummary> pageRes = baseMapper.selectPage(page, queryWrapper);
        return PageDTO.create(pageRes, ms::toDTO);

    }
}
