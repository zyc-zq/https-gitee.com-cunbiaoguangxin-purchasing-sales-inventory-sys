package com.zeroone.star.report.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j8.report.ProductStockBalanceDTO;
import com.zeroone.star.project.dto.j8.report.ProductStockDTO;
import com.zeroone.star.project.query.j8.report.ProductStockBalanceQuery;
import com.zeroone.star.report.entity.ProductStockBalanceView;
import com.zeroone.star.report.mapper.ProductStockBalanceViewMapper;
import com.zeroone.star.report.service.IProductStockBalanceViewService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * <p>
 * VIEW 服务实现类
 * </p>
 *
 * @author fy
 * @since 2025-11-03
 */
@Service
public class ProductStockBalanceViewServiceImpl extends ServiceImpl<ProductStockBalanceViewMapper, ProductStockBalanceView> implements IProductStockBalanceViewService {

    @Resource
    StockBalanceMapper ms;
    @Resource
    ProductStockBalanceViewMapper mapper;
    @Override
    public PageDTO<ProductStockBalanceDTO> getProductStocksByCondition(ProductStockBalanceQuery queryDTO) {
        // 1. 构建分页对象（如需分页）
        Page<ProductStockBalanceView> page = new Page<>(queryDTO.getPageIndex(), queryDTO.getPageSize());

        // 2. 构建查询条件
        QueryWrapper<ProductStockBalanceView> queryWrapper = new QueryWrapper<>();

        // 核心：指定要查询的字段（替换为实际需要的数据库列名）
        queryWrapper.select( "product_name", "product_code","specification","unit"
                ,"warehouse_name","warehouse_stock_qty","warehouse_stock_cost"
                ,"warehouse_total_cost"," total_stock_qty","total_stock_cost"
                , "total_cost","product_unique_id");


        // 2.1 商品名称：模糊查询（如输入“哇哈哈”，匹配“哇哈哈纯净水”“哇哈哈饮料”）
        if (queryDTO.getProductName() != null && !queryDTO.getProductName().trim().isEmpty()) {
            queryWrapper.like("product_name", queryDTO.getProductName().trim());
        }

        // 2.2 仓库信息：多仓库筛选（in查询，如warehouseInfo=[1,2]，匹配仓库ID为1或2的数据）
        if (queryDTO.getWarehouseInfo() != null && !queryDTO.getWarehouseInfo().isEmpty()) {
            queryWrapper.in("warehouse_id", queryDTO.getWarehouseInfo());
        }

        // 2.3 查询日期：精确匹配（筛选指定日期的库存，假设数据库字段是date类型）
       /* if (queryDTO.getQueryDate() != null) {
            queryWrapper.eq("query_date", queryDTO.getQueryDate());
        }*/
        // 2.5 时间范围条件（创建/更新时间在[startDate, endDate]之间）
       /* if (queryDTO.getQueryDate() != null) {
            // 大于等于开始时间（若数据库字段是datetime，可拼接" 00:00:00"）
            queryWrapper.ge("query_date", queryDTO.getQueryDate());
        }*/
        if (queryDTO.getQueryDate() != null) {
            // 小于等于结束时间（若数据库字段是datetime，可拼接" 23:59:59"）
            queryWrapper.le("query_date",queryDTO.getQueryDate());
        }



        // 3. 调用DAO层查询：分页查询数据
        Page<ProductStockBalanceView> pageRes = mapper.selectPage(page, queryWrapper);

        // 4. 转换实体：StockBalanceSummary（数据库实体）→ ProductStockDTO（前端DTO）


        return PageDTO.create(pageRes,ms::doToDTO);


    }
}

