package com.zeroone.star.finance.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zeroone.star.finance.entity.InvoiceSummaryView;
import com.zeroone.star.finance.mapper.InvoiceSummaryViewMapper;
import com.zeroone.star.finance.service.IInvoiceSummaryViewService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j8.finance.tradeinvoice.PurchaseSaleInvoiceDTO;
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
}
