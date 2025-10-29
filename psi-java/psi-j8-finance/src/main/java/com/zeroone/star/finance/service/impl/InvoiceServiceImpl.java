package com.zeroone.star.finance.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zeroone.star.finance.entity.Invoice;
import com.zeroone.star.finance.mapper.InvoiceMapper;
import com.zeroone.star.finance.service.IInvoiceService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j8.finance.tradeinvoice.TradeInvoiceDTO;
import com.zeroone.star.project.query.j8.finance.tradeinvoice.TradeInvoiceQuery;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.project.vo.j8.finance.TradeInvoiceVO;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 发票详情 服务实现类
 * </p>
 *
 * @author 幻風
 * @since 2025-10-24
 */
@Service
public class InvoiceServiceImpl extends ServiceImpl<InvoiceMapper, Invoice> implements IInvoiceService {

    /**
     * 1.获取发票列表（支持条件查询 + 分页）
     * @param tradeInvoiceQuery
     * @return
     */
    @Override
    public PageDTO<TradeInvoiceVO> listTradeInvoice(TradeInvoiceQuery tradeInvoiceQuery) {
        // 创建分页对象
        Page<Invoice> page = new Page<>(tradeInvoiceQuery.getPageIndex(), tradeInvoiceQuery.getPageSize());

        // 构建查询条件
        QueryWrapper<Invoice> queryWrapper = new QueryWrapper<>();

        // 添加各种查询条件
        if (StringUtils.isNotBlank(tradeInvoiceQuery.getSupplier())) {
            queryWrapper.like("data", tradeInvoiceQuery.getSupplier());
        }
        if (StringUtils.isNotBlank(tradeInvoiceQuery.getCustomer())) {
            queryWrapper.like("data", tradeInvoiceQuery.getCustomer());
        }
        if (StringUtils.isNotBlank(tradeInvoiceQuery.getNumber())) {
            queryWrapper.like("number", tradeInvoiceQuery.getNumber());
        }
        if (tradeInvoiceQuery.getStartDate() != null) {
            queryWrapper.ge("time", tradeInvoiceQuery.getStartDate());
        }
        if (tradeInvoiceQuery.getEndDate() != null) {
            queryWrapper.le("time", tradeInvoiceQuery.getEndDate());
        }
//        if (StringUtils.isNotBlank(tradeInvoiceQuery.getInvoiceStatus())) {
//            queryWrapper.eq("invoice_status", tradeInvoiceQuery.getInvoiceStatus());
//        }
        if (StringUtils.isNotBlank(tradeInvoiceQuery.getType())) {
            queryWrapper.eq("type", tradeInvoiceQuery.getType());
        }

        // 执行分页查询
        Page<Invoice> resultPage = this.page(page, queryWrapper);

        // 转换结果为VO对象
        List<TradeInvoiceVO> voList = resultPage.getRecords().stream()
                .map(record -> {
                    TradeInvoiceVO vo = new TradeInvoiceVO();
                    BeanUtils.copyProperties(record, vo);
                    return vo;
                })
                .collect(Collectors.toList());

        // 返回分页结果
        return new PageDTO<TradeInvoiceVO>(tradeInvoiceQuery.getPageIndex(),tradeInvoiceQuery.getPageSize(),resultPage.getTotal(),resultPage.getPages(),voList  );

    }

    /**
     * 2.开票（新增发票数据）
     * @param tradeInvoiceDTO
     */
    @Override
    public void addTradeInvoice(TradeInvoiceDTO tradeInvoiceDTO) {
        if (tradeInvoiceDTO == null){
            //抛出异常
            throw new RuntimeException("发票数据不能为空");
        }
        if(tradeInvoiceDTO.getNumber()==null || tradeInvoiceDTO.getNumber() == ""){
            throw new RuntimeException("发票号码不能为空");
        }
        // 创建发票实体对象
        Invoice invoice = new Invoice();

        BeanUtils.copyProperties(tradeInvoiceDTO, invoice);

        // 设置金额类型转换（tradeInvoiceDTO中的total是String，Invoice中是BigDecimal）
        if (StringUtils.isNotBlank(tradeInvoiceDTO.getTotal())) {
            invoice.setMoney(new BigDecimal(tradeInvoiceDTO.getTotal()));
        }

        // 生成唯一ID（UUID）
//        invoice.setId(java.util.UUID.randomUUID().toString());

        // 执行插入操作
        this.save(invoice);
    }

}
