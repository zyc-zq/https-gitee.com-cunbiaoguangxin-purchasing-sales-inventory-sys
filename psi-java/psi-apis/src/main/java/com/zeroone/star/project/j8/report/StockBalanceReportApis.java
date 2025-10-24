package com.zeroone.star.project.j8.report;

import com.zeroone.star.project.dto.PageDTO;

import com.zeroone.star.project.dto.j8.report.ProductStockDTO;
import com.zeroone.star.project.query.j8.report.ProductStockBalanceQuery;
import com.zeroone.star.project.vo.JsonVO;

import org.springframework.web.multipart.MultipartFile;

/**
 * 商品库存余额报表接口
 *  获取全部
 *  新增
 *  删除
 *  修改
 *  查询
 * - 获取报表（支持条件查询 + 分页）
 * - 导出数据（Excel / CSV）
 * autor:冯烨
 */
public interface StockBalanceReportApis {
    /**
     * 获取所有产品库存信息
     * @return 产品库存数据传输对象列表
     */
         JsonVO<PageDTO<ProductStockDTO>> getAllProductStocks();



    /**
     * 带条件查询产品库存信息
     * @param queryDTO 包含查询条件的数据传输对象
     * @return 产品库存分页数据传输对象
     * autor:冯烨
     */
        JsonVO<PageDTO<ProductStockDTO>>  getProductStocksByCondition(ProductStockBalanceQuery queryDTO);


    /**
     * 导出产品库存数据为 CSV
     * @param file 导出
     * @return 包含 CSV 数据的响应视图对象
     * autor:冯烨
     */
    JsonVO< StockBalanceReportApis> exportProductStocksToCsv(MultipartFile file);







    /**
     * 导出产品库存数据为 Excel
     * @param queryDTO 查询条件数据传输对象
     * @return 包含 Excel 数据的响应视图对象
     * autor:冯烨
     */
             //    ResponseEntity<byte[]> exportProductStocksToExcel();







    /**
     * 导入其它支出单数据（Excel/CSV）
     * @param file 上传的Excel或CSV文件
     * @return 导入结果统计信息
     */
    //JsonVO<OtherExpenseImportResultDTO> importExpenseData(MultipartFile file);








    /**
     * 修改产品库存
     * @param productStockDTO 产品库存数据传输对象，包含要修改的库存信息（需包含标识库存的关键信息，如ID等）
     * @return 操作结果的响应视图对象，可包含是否成功等信息
     * autor: 冯烨
     */
    /*JsonVO<Boolean> updateProductStock(ProductStockDTO productStockDTO);

*/

    /**
     * 删除产品库存
     * @param id 要删除的产品库存记录的ID
     * @return 操作结果的响应视图对象，可包含是否成功等信息
     * autor: 冯烨
     */
  /*  JsonVO<Boolean> deleteProductStock(Long id);
*/


}
