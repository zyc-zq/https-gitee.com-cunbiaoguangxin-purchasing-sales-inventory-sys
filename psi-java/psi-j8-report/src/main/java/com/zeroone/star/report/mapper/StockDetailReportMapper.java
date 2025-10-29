package com.zeroone.star.report.mapper;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zeroone.star.project.query.j8.report.StockDetailReportQuery;
import com.zeroone.star.project.vo.j8.report.StockDetailReportVO;
import com.zeroone.star.report.entity.SummaryDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface StockDetailReportMapper {
    /**
     * 分页查询库存明细报表
     * @param page 分页对象
     * @param query 查询条件
     * @return 分页结果
     */
    Page<SummaryDO> pageQuery(Page<StockDetailReportVO> page, StockDetailReportQuery query);

    @Select("select * from summary")
    List<SummaryDO> list();
}
