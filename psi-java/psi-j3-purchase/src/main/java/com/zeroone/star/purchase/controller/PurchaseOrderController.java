package com.zeroone.star.purchase.controller;

import com.zeroone.star.project.j3.purchase.PurchaseOrderApis;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @Author: 小夏
 * @CreateTime: 2025-10-18
 * @Description: 采购订单接口功能
 * @Version: 1.0
 */
@RestController
@RequestMapping("purchase-order")
@Api(tags = "采购管理-采购订单")
public class PurchaseOrderController implements PurchaseOrderApis {

    @ApiOperation("导出采购订单详细报表")
    @GetMapping("/export/detail")
    @Override
    public ResponseEntity<byte[]> exportPurchaseOrderDetailReport(List<String> ids) {
        // TODO: 实现导出采购订单详细报表的逻辑
        return null;
    }
}
