package com.zeroone.star.project.j8.report;

import com.zeroone.star.project.query.j8.report.SummaryQuery;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.project.vo.j8.report.SummaryVO;

import java.util.List;

/**
 * 商品收发明细报表接口
 * - 获取报表（支持条件查询 + 分页）
 * - 导出数据（Excel / CSV）
 */
public interface StockDetailReportApis {

    /**
     * 获取报表（支持条件查询 + 分页）
     *
     * @param query 查询条件
     * @return 报表数据
     */
    JsonVO<List<SummaryVO>> getSummaryList(SummaryQuery query);

    /**
     * 导出数据（Excel / CSV）
     *
     * @param query 查询条件
     * @return 导出结果
     */
    JsonVO<String> exportSummaryData(SummaryQuery query);
}
