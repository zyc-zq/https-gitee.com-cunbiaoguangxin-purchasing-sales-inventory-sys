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
        Long pageIndex = query.getPageIndex();
        Long pageSize = query.getPageSize();
        Page<PurchaseOrderSummaryFormDTO> page;
        if(pageIndex > 0 && pageSize > 0){
            page = new Page<>(query.getPageIndex(), query.getPageSize());
        }else{
            // 查所有：MyBatis-Plus 支持 size = -1 表示不限制
            page = new Page<>( 1, -1);
        }
        Page<PurchaseOrderSummaryFormDTO> pageRes = baseMapper.listPurchaseSummary(page, query);
        return PageDTO.create(pageRes);
    }
}
