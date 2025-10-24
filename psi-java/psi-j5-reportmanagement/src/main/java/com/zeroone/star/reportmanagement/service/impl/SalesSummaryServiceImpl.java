package com.zeroone.star.reportmanagement.service.impl;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j5.salesreport.SalesSummaryDTO;
import com.zeroone.star.project.query.j5.salesreport.SalesSummaryQuery;
import com.zeroone.star.reportmanagement.service.SalesSummaryService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/*
* 销售汇总表实现类
* */
@Service
@Slf4j
public class SalesSummaryServiceImpl implements SalesSummaryService {

    /*
     * 销售汇总表分页查询
     * */
    public PageDTO<SalesSummaryDTO> query(SalesSummaryQuery query) {
        // 开始分页查询

        return null;
    }
}
