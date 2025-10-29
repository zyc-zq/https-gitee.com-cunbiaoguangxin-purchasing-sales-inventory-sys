package com.zeroone.star.finance.service.impl;

import com.zeroone.star.finance.entity.InvoiceOneResult;
import com.zeroone.star.finance.entity.InvoicePageResult;
import com.zeroone.star.finance.entity.Invoice;
import com.zeroone.star.finance.mapper.InvoiceMapper;
import com.zeroone.star.finance.service.IInvoiceService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;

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
     * 查询购销发票
     * @return List<InvoiceOneResult>
     */
    public InvoicePageResult selectInvoiceOneResult() {
        List<InvoiceOneResult> invoiceOneResults = baseMapper.selectInvoiceOneResult();

        return null;
    }
}
