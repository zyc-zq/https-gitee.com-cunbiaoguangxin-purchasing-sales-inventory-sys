package com.zeroone.star.reportmanagement.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j5.salesreport.SalesItemDTO;
import com.zeroone.star.project.dto.j5.salesreport.SalesSummaryDTO;
import com.zeroone.star.project.dto.j5.salesreport.SummaryDTO;
import com.zeroone.star.project.query.j5.salesreport.SalesSummaryQuery;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.reportmanagement.entity.SalesSummaryDO;
import com.zeroone.star.reportmanagement.mapper.salesreport.SalesSummaryMapper;
import com.zeroone.star.reportmanagement.service.SalesSummaryService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;

import static java.util.Optional.ofNullable;
import static javafx.beans.binding.Bindings.convert;

/*
* 销售汇总表实现类
* */
@Service
@Slf4j
public class SalesSummaryServiceImpl implements SalesSummaryService {

    @Autowired
    private SalesSummaryMapper salesSummaryMapper;

    /*
     * 销售汇总表分页查询
     * */
    public PageDTO<SalesSummaryDTO> query(SalesSummaryQuery query) {
//
//        // 构建分页查询对象
//        Page<SalesSummaryDTO> page = new Page<>(query.getPageIndex(),query.getPageSize());
//
//        // 直接查询DO列表
//        List<SalesSummaryDO> doList = salesSummaryMapper.selectSalesSummaryPage(query);
        Page<SalesSummaryDO> page = new Page<>(query.getPageIndex(), query.getPageSize());
        IPage<SalesSummaryDO> result = salesSummaryMapper.selectSalesSummaryPage(page, query);

        List<SalesSummaryDTO>  list = new ArrayList<>();

        for (SalesSummaryDO salesSummaryDO : result.getRecords()) {
            SalesSummaryDTO salesSummaryDTO = new SalesSummaryDTO();
            salesSummaryDTO.setProductName(salesSummaryDO.getProductName());
            salesSummaryDTO.setAttribute(salesSummaryDO.getAttribute());
            salesSummaryDTO.setWarehouse(salesSummaryDO.getWarehouse());
            salesSummaryDTO.setUnit(salesSummaryDO.getUnit());

            // 销售单
            SalesItemDTO salesItemDTO = new SalesItemDTO();
            salesItemDTO.setQuantity(salesSummaryDO.getSalesCount() != null ? salesSummaryDO.getSalesCount() : 0);
            salesItemDTO.setPrice(salesSummaryDO.getSalesPrice() != null ? salesSummaryDO.getSalesPrice() : BigDecimal.ZERO);
            salesItemDTO.setAmount(salesSummaryDO.getSalesTotalPrice() != null ? salesSummaryDO.getSalesTotalPrice() : BigDecimal.ZERO);
            salesSummaryDTO.setSales(salesItemDTO);

            // 销售退货单
            SalesItemDTO returnsSalesItemDTO = new SalesItemDTO();
            returnsSalesItemDTO.setQuantity(salesSummaryDO.getReturnCount() != null ? salesSummaryDO.getReturnCount() : 0);
            returnsSalesItemDTO.setPrice(salesSummaryDO.getReturnPrice() != null ? salesSummaryDO.getReturnPrice() : BigDecimal.ZERO);
            returnsSalesItemDTO.setAmount(salesSummaryDO.getReturnTotalPrice() != null ? salesSummaryDO.getReturnTotalPrice() : BigDecimal.ZERO);
            salesSummaryDTO.setReturnSales(returnsSalesItemDTO);// 将销售退货单封装数据传参

            // 计算汇总
            SummaryDTO summaryDTO = new SummaryDTO();
            summaryDTO.setTotalQuantity(
                    salesItemDTO.getQuantity() - returnsSalesItemDTO.getQuantity()
            );
            summaryDTO.setTotalAmount(
                    salesItemDTO.getAmount().subtract(returnsSalesItemDTO.getAmount())
            );

            salesSummaryDTO.setSummary(summaryDTO);// 将汇总数据封装传参
            list.add(salesSummaryDTO);
        }

        PageDTO<SalesSummaryDTO> pageDTO = new PageDTO<>();
        pageDTO.setPageIndex( result.getCurrent());
        pageDTO.setPageSize(result.getSize());
        pageDTO.setTotal(result.getTotal());
        pageDTO.setRows(list);

        return pageDTO;
    }



}
