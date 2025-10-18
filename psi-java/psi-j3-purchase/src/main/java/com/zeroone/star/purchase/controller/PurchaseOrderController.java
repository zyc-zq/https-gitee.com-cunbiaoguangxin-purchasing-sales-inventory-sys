package com.zeroone.star.purchase.controller;

import com.zeroone.star.project.j3.purchase.PurchaseOrderApis;
import io.swagger.annotations.Api;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
}
