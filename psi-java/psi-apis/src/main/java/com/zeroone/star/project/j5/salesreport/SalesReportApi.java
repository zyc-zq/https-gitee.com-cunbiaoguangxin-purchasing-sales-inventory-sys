package com.zeroone.star.project.j5.salesreport;


import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j5.salesreport.SalesSummaryDTO;
import com.zeroone.star.project.query.j5.salesreport.SalesSummaryQuery;
import com.zeroone.star.project.vo.JsonVO;
import org.springframework.http.ResponseEntity;

/**
 * 销售报表Api
 * @author yu
 * @date 2025/10/18
 */
public interface SalesReportApi {
    /**
     * 查询销售汇总表
     * @param query 查询参数
     * @return 销售汇总表
     */
    JsonVO<PageDTO<SalesSummaryDTO>> listSalesSummary(SalesSummaryQuery  query);

    /**
     * 导出销售汇总表
     * @param query
     * @return 销售汇总表下载文件
     */
    ResponseEntity<byte[]> exportSalesSummaryToExcel(SalesSummaryQuery query);
}
