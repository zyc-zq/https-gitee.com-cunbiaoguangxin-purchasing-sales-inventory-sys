package com.zeroone.star.sale.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j4.sale.SaleReturnDTO;
import com.zeroone.star.project.dto.j4.sale.SaleReturnInfoDTO;
import com.zeroone.star.project.query.j4.sale.SaleReturnQuery;
import com.zeroone.star.sale.mapper.SaleReturnMapper;
import com.zeroone.star.sale.service.SaleReturnFormService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;

@Service
public class SaleReturnFormServiceImpl implements SaleReturnFormService {

    @Resource
    SaleReturnMapper saleReturnMapper;

    @Override
    public PageDTO<SaleReturnDTO> pageSaleReturn(SaleReturnQuery saleReturnQuery) {

        Long pageSize = saleReturnQuery.getPageSize() < 1 ? 10 : saleReturnQuery.getPageSize();
        Long pageIndex = saleReturnQuery.getPageIndex() < 1 ? 1 : saleReturnQuery.getPageIndex();

        Page<SaleReturnDTO> page = new Page<>(pageIndex, pageSize);
        Page<SaleReturnDTO> resultPage = saleReturnMapper.selectSaleReturnPage(page, saleReturnQuery);

        PageDTO<SaleReturnDTO> pageDTO = PageDTO.create(resultPage);

        return pageDTO;
    }

    @Override
    public List<SaleReturnInfoDTO> listSaleReturnInfo(String id) {
        List<SaleReturnInfoDTO> list = saleReturnMapper.selectSaleRReturnInfo(id);
        return Collections.emptyList();
    }
}
