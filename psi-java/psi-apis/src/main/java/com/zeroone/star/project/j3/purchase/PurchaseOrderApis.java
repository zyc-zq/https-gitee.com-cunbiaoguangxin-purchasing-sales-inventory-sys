package com.zeroone.star.project.j3.purchase;

import io.swagger.annotations.ApiOperation;
import org.springframework.http.ResponseEntity;

import java.util.List;

/**
 * @Author: 小夏
 * @CreateTime: 2025-10-18
 * @Description:采购订单相关接口定义
 * @Version: 1.0
 */
public interface PurchaseOrderApis {

    /**
     * 导出采购订单详细报表
     * @param ids 采购订单id列表
     * @return ResponseEntity<byte[]> 文件流
     */
    @ApiOperation("导出采购订单详细报表")
    ResponseEntity<byte[]> exportPurchaseOrderDetailReport(List<String> ids);
}
