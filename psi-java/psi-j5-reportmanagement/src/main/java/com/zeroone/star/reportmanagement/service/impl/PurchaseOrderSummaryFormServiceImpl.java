package com.zeroone.star.reportmanagement.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j5.procurementreport.PurchaseOrderSummaryFormDTO;
import com.zeroone.star.project.query.j5.procurementreport.PurchaseOrderSummaryFormQuery;
import com.zeroone.star.reportmanagement.mapper.procurementreport.PurchaseOrderSummaryFormMapper;
import com.zeroone.star.reportmanagement.service.PurchaseOrderSummaryFormService;
import org.springframework.stereotype.Service;

@Service
public class PurchaseOrderSummaryFormServiceImpl extends ServiceImpl<PurchaseOrderSummaryFormMapper,PurchaseOrderSummaryFormDTO> implements PurchaseOrderSummaryFormService {


    @Override
    public PageDTO<PurchaseOrderSummaryFormDTO> listPurchaseSummary(PurchaseOrderSummaryFormQuery query) {
        Page<PurchaseOrderSummaryFormDTO> page = new Page<>(query.getPageIndex(), query.getPageSize());
        Page<PurchaseOrderSummaryFormDTO> pageRes = baseMapper.listPurchaseSummary(page, query);
        return PageDTO.create(pageRes);
    }
}
