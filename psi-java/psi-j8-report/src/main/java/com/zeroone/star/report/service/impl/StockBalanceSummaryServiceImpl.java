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
import org.springframework.beans.BeanUtils;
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
        /*// 构建分页查询对象
        Page<StockBalanceSummary> page = new Page<>(queryDTO.getPageIndex(), queryDTO.getPageSize());
        // 构建查询条件对象
        QueryWrapper<StockBalanceSummary> queryWrapper = new QueryWrapper<>();
       // queryWrapper.orderBy(true, false, "IFNULL(`update_time`,`create_time`)");
       // queryWrapper.orderBy(true, false, "id");
        // 分页查询
        Page<StockBalanceSummary> pageRes = baseMapper.selectPage(page, queryWrapper);
        return PageDTO.create(pageRes, ms::toDTO);*/
        // 1. 构建分页参数（从queryDTO获取pageNum、pageSize，继承自PageQuery）
        Page<StockBalanceSummary> page = new Page<>(queryDTO.getPageIndex(), queryDTO.getPageSize());

        // 2. 构建查询条件（QueryWrapper）：非空条件才添加
        QueryWrapper<StockBalanceSummary> queryWrapper = new QueryWrapper<>();

        // 2.1 商品名称：模糊查询（如输入“哇哈哈”，匹配“哇哈哈纯净水”“哇哈哈饮料”）
        if (queryDTO.getProductName() != null && !queryDTO.getProductName().trim().isEmpty()) {
            queryWrapper.like("product_name", queryDTO.getProductName().trim());
        }

        // 2.2 仓库信息：多仓库筛选（in查询，如warehouseInfo=[1,2]，匹配仓库ID为1或2的数据）
        if (queryDTO.getWarehouseInfo() != null && !queryDTO.getWarehouseInfo().isEmpty()) {
            queryWrapper.in("warehouse_id", queryDTO.getWarehouseInfo());
        }

        // 2.3 查询日期：精确匹配（筛选指定日期的库存，假设数据库字段是date类型）
        if (queryDTO.getQueryDate() != null) {
            queryWrapper.eq("stock_date", queryDTO.getQueryDate());
        }

        // 3. 调用DAO层查询：分页查询数据
        Page<StockBalanceSummary> pageRes = baseMapper.selectPage(page, queryWrapper);

       /* // 4. 转换实体：StockBalanceSummary（数据库实体）→ ProductStockDTO（前端DTO）
        List<ProductStockDTO> dtoList = resultPage.getRecords().stream()
                .map(entity -> {
                    ProductStockDTO dto = new ProductStockDTO();
                    BeanUtils.copyProperties(entity, dto); // 复制相同字段
                    // 若有特殊字段（如枚举转换、计算字段），需手动赋值
                    // 例：dto.setTalCost(entity.getUnitCost() * entity.getQuantity());
                    return dto;
                })
                .collect(Collectors.toList());*/
        return PageDTO.create(pageRes, ms::toDTO);

        // 5. 封装分页DTO：返回总条数、当前页数据
    /*    return new PageDTO<>(
                resultPage.getTotal(), // 总记录数
                resultPage.getCurrent(), // 当前页码
                resultPage.getSize(), // 每页条数
                dtoList // 当前页数据
        );*/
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
