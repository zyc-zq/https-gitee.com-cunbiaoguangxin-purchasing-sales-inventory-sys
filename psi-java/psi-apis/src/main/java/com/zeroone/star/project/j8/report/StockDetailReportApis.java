package com.zeroone.star.project.j8.report;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.query.j8.report.DetailReportQuery;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.project.vo.j8.report.DetailReportVO;

/**
 * 商品收发明细报表接口
 * - 获取报表（支持条件查询 + 分页）
 * - 导出数据（Excel / CSV）
 */
public interface StockDetailReportApis {
    JsonVO<PageDTO<DetailReportVO>> getDetailList(DetailReportQuery query);
    JsonVO<String> exportDetailData();
}
