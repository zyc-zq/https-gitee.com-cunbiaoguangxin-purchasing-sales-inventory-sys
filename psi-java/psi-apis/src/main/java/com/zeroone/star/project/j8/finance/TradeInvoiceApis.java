package com.zeroone.star.project.j8.finance;

import io.swagger.annotations.ApiModelProperty;
import org.springframework.http.ResponseEntity;

/**
 * 购销发票接口
 * ---------------------------------
 * 功能模块：
 * 1. 获取发票列表（支持条件查询 + 分页）
 * 2. 开票（新增发票数据）
 * 3. 导出发票数据（Excel/CSV）
 * 4. 获取购销发票报表（支持条件查询 + 分页）
 * 5. 导出报表数据（Excel/CSV）
 */
public interface TradeInvoiceApis {
    /**
     * 导出商品收发汇总表报表
     * @return
     */
    @ApiModelProperty("导出商品收发汇总表报表")
    ResponseEntity<byte[]> exportInvoiceExcel();
}
