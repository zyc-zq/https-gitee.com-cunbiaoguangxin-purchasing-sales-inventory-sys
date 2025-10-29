package com.zeroone.star.reportmanagement.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j5.procurementreport.PurchaseOrderTrackingFormDTO;
import com.zeroone.star.project.query.j5.procurementreport.PurchaseOrderTrackingFormQuery;
import com.zeroone.star.reportmanagement.mapper.procurementreport.PurchaseOrderTrackingFormMapper;
import com.zeroone.star.reportmanagement.service.PurchaseOrderTrackingFormService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * @author yu
 * @date 2025/10/23
 */
@Service
@Transactional
public class PurchaseOrderTrackingFormServiceImpl implements PurchaseOrderTrackingFormService {

    @Autowired
    PurchaseOrderTrackingFormMapper mapper;

    @Override
    public PageDTO<PurchaseOrderTrackingFormDTO> listPurchaseOrderTrackingForm(PurchaseOrderTrackingFormQuery query) {
        Page<PurchaseOrderTrackingFormDTO> page = new Page<>(query.getPageIndex(), query.getPageSize());
        mapper.selectPurchaseOrderTrackingForm(page,query);
        return PageDTO.create(page);
    }

    @Override
    public List<PurchaseOrderTrackingFormDTO> listAllForExport(PurchaseOrderTrackingFormQuery query) {
        return mapper.selectAllForExport(query);
    }
}
