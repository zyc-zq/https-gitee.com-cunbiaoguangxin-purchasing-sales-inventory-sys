package com.zeroone.star.report.service.impl;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.query.j8.report.StockDetailReportQuery;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.project.vo.j8.report.StockDetailReportVO;
import com.zeroone.star.report.mapper.StockDetailReportMapper;
import com.zeroone.star.report.service.StockDetailReportService;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

@Service
public class StockDetailReportServiceImpl implements StockDetailReportService {

    private final StockDetailReportMapper stockDetailReportMapper;

    public StockDetailReportServiceImpl(StockDetailReportMapper stockDetailReportMapper) {
        this.stockDetailReportMapper = stockDetailReportMapper;
    }


    @Override
    public JsonVO<PageDTO<StockDetailReportVO>> listStockDetail(StockDetailReportQuery stockDetailReportQuery) {

        // 使用MyBatis-Plus分页插件
        Page<StockDetailReportVO> page = new Page<>((int) stockDetailReportQuery.getPageIndex(), (int) stockDetailReportQuery.getPageSize());
        Page<StockDetailReportVO> resultPage = stockDetailReportMapper.pageQuery(page, stockDetailReportQuery);

        // 将MyBatis-Plus的Page对象转换为PageDTO
        PageDTO<StockDetailReportVO> pageDTO = PageDTO.create(resultPage);
        return JsonVO.success(pageDTO);
    }
}
