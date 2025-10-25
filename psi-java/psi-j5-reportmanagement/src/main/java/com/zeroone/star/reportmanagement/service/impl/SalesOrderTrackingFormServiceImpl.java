package com.zeroone.star.reportmanagement.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j5.salesreport.SalesOrderTrackingFormDTO;
import com.zeroone.star.project.query.j5.salesreport.SalesOrderTrackingFormQuery;
import com.zeroone.star.reportmanagement.mapper.salesreport.SalesOrderTrackingFormMapper;
import com.zeroone.star.reportmanagement.service.SalesOrderTrackingFormService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 销售订单跟踪表服务实现
 *
 * @author leyu
 * @date 2025-10-23
 */

@Service
public class SalesOrderTrackingFormServiceImpl implements SalesOrderTrackingFormService {

    @Autowired
    private SalesOrderTrackingFormMapper mapper;

    @Override
    public PageDTO<SalesOrderTrackingFormDTO> listAll(SalesOrderTrackingFormQuery query) {
        Page<SalesOrderTrackingFormDTO> page = new Page<>(query.getPageIndex(), query.getPageSize());
        Page<SalesOrderTrackingFormDTO> result = mapper.selectSalesOrderTracking(page, query);

        return PageDTO.create(result);
    }
}
