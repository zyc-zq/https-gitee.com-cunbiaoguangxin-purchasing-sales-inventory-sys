package com.zeroone.star.project.j8.report;

import com.zeroone.star.project.dto.PageDTO;

import com.zeroone.star.project.dto.j8.report.ProductStockBalanceDTO;
import com.zeroone.star.project.dto.j8.report.ProductStockDTO;
import com.zeroone.star.project.query.j8.report.ProductStockBalanceQuery;
import com.zeroone.star.project.vo.JsonVO;

import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

/**
 * 商品库存余额报表接口
 * 获取全部
 * 新增
 * 删除
 * 修改
 * 查询
 * - 获取报表（支持条件查询 + 分页）
 * - 导出数据（Excel / CSV）
 * autor:冯烨
 */
public interface StockBalanceReportApis {
    /**
     * 带条件查询产品库存信息
     *
     * @param queryDTO 包含查询条件的数据传输对象
     * @return 产品库存分页数据传输对象
     * autor:冯烨
     */
    JsonVO<PageDTO<ProductStockBalanceDTO>> getProductStocksByCondition(ProductStockBalanceQuery queryDTO);


    /**
     * 导出产品库存数据为 CSV
     *
     * @return 包含 CSV 数据的响应视图对象
     * autor:冯烨
     */
   /* JsonVO<StockBalanceReportApis> exportProductStocksToCsv();*/
    ResponseEntity<byte[]> exportProductStocksToCsv(ProductStockBalanceQuery queryDTO);

    /**
     * 导出产品库存数据为 Excel
     *
     * @return 包含 Excel 数据的响应视图对象
     * autor:冯烨
     */
    ResponseEntity<byte[]> exportProductStocksToExcel(ProductStockBalanceQuery queryDTO);
}
