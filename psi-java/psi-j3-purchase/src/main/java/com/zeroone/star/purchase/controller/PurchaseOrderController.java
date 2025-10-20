package com.zeroone.star.purchase.controller;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j3.purchase.GeneratePurchaseDataDTO;
import com.zeroone.star.project.dto.j3.purchase.PurchaseOrderDetailDTO;
import com.zeroone.star.project.dto.j3.purchase.PurchaseOrderListDTO;
import com.zeroone.star.project.j3.purchase.PurchaseOrderApis;
import com.zeroone.star.project.query.j3.purchase.PurchaseOrderQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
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
    @GetMapping()
    @ApiOperation("获取采购订单列表")
    @Override
    public JsonVO<PageDTO<PurchaseOrderListDTO>> listPurchaseOrders(PurchaseOrderQuery query) {
        return null;
    }

    @GetMapping("/detail")
    @ApiOperation("获取指定采购订单详情")
    @Override
    public JsonVO<PurchaseOrderDetailDTO> getDetailPurchaseOrder(String id) {
        return null;
    }

    @GetMapping("/generate-purchaseData")
    @ApiOperation("获取生成采购单数据")
    @Override
    public JsonVO<GeneratePurchaseDataDTO> generatePurchaseData(GeneratePurchaseDataDTO dto) {
        return null;
    }

    @PutMapping("/approve-purchaseOrders")
    @ApiOperation("批量审核采购订单")
    @Override
    public JsonVO<String> batchApprovePurchaseOrders(List<String> ids) {
        return null;
    }

    @PutMapping("/unaudit-purchaseOrders")
    @ApiOperation("批量反审核采购订单")
    @Override
    public JsonVO<String> batchUnauditPurchaseOrders(List<String> ids) {
        return null;
    }
}
