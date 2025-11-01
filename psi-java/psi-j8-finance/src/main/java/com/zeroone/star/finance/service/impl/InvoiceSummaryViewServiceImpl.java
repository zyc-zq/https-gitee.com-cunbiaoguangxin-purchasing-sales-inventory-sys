package com.zeroone.star.finance.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zeroone.star.finance.entity.InvoiceSummaryView;
import com.zeroone.star.finance.mapper.InvoiceSummaryViewMapper;
import com.zeroone.star.finance.service.IInvoiceSummaryViewService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j8.finance.tradeinvoice.PurchaseSaleInvoiceDTO;
import com.zeroone.star.project.query.j8.finance.tradeinvoice.PurchaseSaleInvoiceQuery;
import com.zeroone.star.project.query.j8.finance.tradeinvoice.TradeInvoiceQuery;
import com.zeroone.star.project.vo.j8.finance.TradeInvoiceVO;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * <p>
 * VIEW 服务实现类
 * </p>
 *
 * @author fy
 * @since 2025-10-30
 */
@Service
public class InvoiceSummaryViewServiceImpl extends ServiceImpl<InvoiceSummaryViewMapper, InvoiceSummaryView> implements IInvoiceSummaryViewService {
    @Resource
    InvoiceSummaryMapper  in;
    @Override
    public PageDTO<PurchaseSaleInvoiceDTO> getTradeInvoice(TradeInvoiceQuery tradeInvoiceQuery) {
        // 构建分页查询对象
        Page<InvoiceSummaryView> page = new Page<>(tradeInvoiceQuery.getPageIndex(), tradeInvoiceQuery.getPageSize());
        // 构建查询条件对象
        QueryWrapper<InvoiceSummaryView> queryWrapper = new QueryWrapper<>();
        // queryWrapper.orderBy(true, false, "IFNULL(`update_time`,`create_time`)");
        // queryWrapper.orderBy(true, false, "id");
        // 分页查询
        Page<InvoiceSummaryView> pageRes = baseMapper.selectPage(page, queryWrapper);
         return PageDTO.create(pageRes, in::toDTO);
    }

    @Override
    public PageDTO<PurchaseSaleInvoiceDTO> listPurchaseSaleInvoices(PurchaseSaleInvoiceQuery query) {
        // 1. 构建分页查询对象（从query获取页码和页大小，PageQuery父类应包含这两个字段）
        Page<InvoiceSummaryView> page = new Page<>(query.getPageIndex(), query.getPageSize());

        // 2. 构建查询条件
        QueryWrapper<InvoiceSummaryView> queryWrapper = new QueryWrapper<>();

        // 2.1 供应商条件（精确匹配）
        if (query.getSupplier() != null && !query.getSupplier().isEmpty()) {
            queryWrapper.eq("往来单位", query.getSupplier());
        }

        // 2.2 客户条件（精确匹配）
        if (query.getCustomer() != null && !query.getCustomer().isEmpty()) {
            queryWrapper.eq("往来单位", query.getCustomer());
        }

        // 2.3 单据编号条件（模糊匹配，支持部分编号查询）
        if (query.getNumber() != null && !query.getNumber().isEmpty()) {
            queryWrapper.like("单据编号", query.getNumber());
        }

        // 2.4 单据类型条件（in查询，支持多类型筛选）
        if (query.getMold() != null && !query.getMold().isEmpty()) {
            queryWrapper.in("单据类型", query.getMold());
        }

        // 2.5 时间范围条件（创建/更新时间在[startDate, endDate]之间）
        if (query.getStartDate() != null) {
            // 大于等于开始时间（若数据库字段是datetime，可拼接" 00:00:00"）
            queryWrapper.ge("单据时间", query.getStartDate());
        }
        if (query.getEndDate() != null) {
            // 小于等于结束时间（若数据库字段是datetime，可拼接" 23:59:59"）
            queryWrapper.le("单据时间", query.getEndDate());
        }

        /*// 2.6 发票号码条件（精确匹配）
        if (query.getInn() != null && !query.getInn().isEmpty()) {
            queryWrapper.eq("inn", query.getInn());
        }*/

        // 2.7 发票状态条件（精确匹配，如"已开票"/"未开票"）
        if (query.getInvoice() != null && !query.getInvoice().isEmpty()) {
            queryWrapper.eq("发票状态", query.getInvoice());
        }

     /*   // 2.8 发票抬头条件（精确匹配，若有该字段）
        if (query.getTitle() != null && !query.getTitle().isEmpty()) {
            queryWrapper.eq("title", query.getTitle());
        }*/

        // 3. 排序条件（沿用项目已有逻辑：优先按更新时间降序，无则用创建时间）
        queryWrapper.orderBy(true, false, "单据时间");

        // 4. 执行分页查询
        Page<InvoiceSummaryView> pageRes = baseMapper.selectPage(page, queryWrapper);

        // 5. 转换为DTO分页对象并返回
        return PageDTO.create(pageRes, in::toDTO);
    }


}
