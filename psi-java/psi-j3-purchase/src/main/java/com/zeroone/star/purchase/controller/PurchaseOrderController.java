package com.zeroone.star.purchase.controller;

import com.zeroone.star.project.j3.purchase.PurchaseOrderApis;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import j3.purchase.BorAddDTO;
import j3.purchase.BorUpdateDTO;
import org.springframework.web.bind.annotation.*;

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

    /**
     * 新增采购订单
     * @param borAddDTO 采购订单数据
     * @return 新增结果
     */
    @PostMapping()
    @ApiOperation("新增采购订单")
    public JsonVO<String> addPurchaseOrder(@RequestBody BorAddDTO borAddDTO) {
        return null;
    }

    /**
     * 修改采购订单
     * @param borUpdateDTO 采购订单数据
     * @return 修改结果
     */
    @ApiOperation("修改采购订单")
    @PutMapping()
    public JsonVO<String> updatePurchaseOrder(@RequestBody BorUpdateDTO borUpdateDTO) {
        return null;
    }

    /**
     * 删除采购订单
     * @param ids 采购订单ID
     * @return 删除结果
     */
    @ApiOperation("删除采购订单")
    @DeleteMapping()
    public JsonVO<String> deletePurchaseOrder(@RequestParam("ids") List<String> ids) {
        return null;
    }
}
