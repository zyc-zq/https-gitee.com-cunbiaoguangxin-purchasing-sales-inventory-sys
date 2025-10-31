package com.zeroone.star.report.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j8.report.ProductStockDTO;
import com.zeroone.star.project.j8.report.StockBalanceReportApis;
import com.zeroone.star.project.query.j8.report.ProductStockBalanceQuery;
import com.zeroone.star.report.entity.StockBalanceSummary;
import com.zeroone.star.report.mapper.StockBalanceSummaryMapper;
import com.zeroone.star.report.service.IStockBalanceSummaryService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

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

    @Override
    public List<ProductStockDTO> getProductStocks() {
        // 查询所有库存记录
        List<StockBalanceSummary> entities = baseMapper.selectList(new QueryWrapper<>());
        // 打印查询到的记录数（关键排查步骤）
        System.out.println("数据库查询到的StockBalanceSummary记录数：" + entities.size());
        // 转换为DTO列表并返回
        return entities.stream()
                .map(ms::toDTO)  // 使用已有的转换工具类进行实体转DTO
                .collect(Collectors.toList());
    }

    @Override
    public StockBalanceReportApis exportProductStocksToCsv() {
        return null;
    }
}
