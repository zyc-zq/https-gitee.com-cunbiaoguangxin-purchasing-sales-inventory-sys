package com.zeroone.star.reportmanagement.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j5.procurementreport.PaymentFormFormDTO;
import com.zeroone.star.project.query.j5.procurementreport.PaymentFormQuery;
import com.zeroone.star.reportmanagement.mapper.procurementreport.PurchasePaymentReportMapper;
import com.zeroone.star.reportmanagement.service.PaymentFormService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentFormServiceImpl implements PaymentFormService {
    private final PurchasePaymentReportMapper reportMapper;

    @Override
    public PageDTO<PaymentFormFormDTO> listPaymentForm(PaymentFormQuery query) {
        // 创建分页对象
        Page<PaymentFormFormDTO> page = new Page<>(query.getPageIndex(), query.getPageSize());

        // 查询数据
        page = reportMapper.selectPurchasePaymentList(page, query);

        // 构建分页结果
        return PageDTO.create(page);
    }
}
