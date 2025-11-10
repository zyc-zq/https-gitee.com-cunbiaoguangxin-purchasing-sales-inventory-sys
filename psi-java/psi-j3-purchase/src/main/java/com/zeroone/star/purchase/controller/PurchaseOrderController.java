package com.zeroone.star.purchase.controller;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j3.purchase.*;
import com.zeroone.star.project.j3.purchase.PurchaseOrderApis;
import com.zeroone.star.project.query.j3.purchase.PurchaseOrderQuery;
import com.zeroone.star.project.vo.JsonVO;

import com.zeroone.star.purchase.service.IBorService;

import com.zeroone.star.purchase.service.*;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;

/**
 * @Author: 小夏
 * @CreateTime: 2025-10-18
 * @Description: 采购订单接口功能
 * @Version: 1.0
 */
@RestController
@RequestMapping("purchase-order")
@Api(tags = "采购管理-采购订单")
@Validated
public class PurchaseOrderController implements PurchaseOrderApis {

    @Resource
    private IBorService borService;

    /**
     * 新增采购订单
     * @param purchaseOrderAddDTO 采购订单数据
     * @return 新增采购订单id
     */
    @PostMapping("add")
    @ApiOperation("新增采购订单")
    public JsonVO<String> addPurchaseOrder(@Validated @RequestBody PurchaseOrderAddDTO purchaseOrderAddDTO) {
        return borService.addPurchaseOrder(purchaseOrderAddDTO);
    }

    /**
     * 修改采购订单
     * @param purchaseOrderUpdateDTO 采购订单数据
     * @return 修改结果
     */
    @ApiOperation("修改采购订单")
    @PutMapping("update")
    public JsonVO<String> updatePurchaseOrder(@Validated @RequestBody PurchaseOrderUpdateDTO purchaseOrderUpdateDTO) {
        return borService.updatePurchaseOrder(purchaseOrderUpdateDTO);
    }

    /**
     * 删除采购订单
     * @param ids 采购订单ID
     * @return 删除结果
     */
    @ApiOperation("删除采购订单(支持批量)")
    @DeleteMapping("delete")
    @Override
    public JsonVO<String> deletePurchaseOrder(@RequestBody List<String> ids) {
        return borService.deletePurchaseOrder(ids);
    }

    @ApiOperation("导出采购订单详细报表")
    @GetMapping("/export/detail")
    @Override
    public ResponseEntity<byte[]> exportPurchaseOrderDetailReport(@RequestBody List<String> ids) {
        return null;
    }


    @Resource
    private IBuyService buyService;

    /**
     * 获取采购订单列表(条件+分页)
     * @Author 待兼唐怀瑟
     * @param query
     * @return
     */
    @GetMapping("/list")
    @ApiOperation("获取采购订单列表(条件+分页)")
    @Override
    public JsonVO<PageDTO<PurchaseOrderListDTO>> listPurchaseOrders(@Validated PurchaseOrderQuery query) {
        return JsonVO.success(borService.listPurchaseOrders(query));
    }

    /**
     * 获取指定采购订单详情
     * @Author 待兼唐怀瑟
     * @param id
     * @return
     */
    @GetMapping("/detail")
    @ApiOperation("获取指定采购订单详情")
    @Override
    public JsonVO<PurchaseOrderDetailDTO> getDetailPurchaseOrder(@RequestParam String id) {
        return JsonVO.success(borService.getPurchaseOrderDetail(id));
    }

    /**
     * 获取生成采购单数据
     * @Author 待兼唐怀瑟
     * @param id
     * @return
     */
    @GetMapping("/generate-purchaseData")
    @ApiOperation("获取生成采购单数据")
    @Override
    public JsonVO<PurchaseNoteGenerateDataDTO> generatePurchaseData(@RequestParam @Validated String id) {
        return JsonVO.success(buyService.generatePurchaseData(id));
    }

    /**
     * 审核/反审核(支持批量)
     * @Author 待兼唐怀瑟
     * @param dto
     * @return
     */
    @PutMapping("/audit")
    @ApiOperation("审核/反审核(支持批量)")
    @Override
    public JsonVO<List<String>> batchApprovePurchaseOrders(@RequestBody @Validated AuditRequestDTO dto) {
        return JsonVO.success(borService.batchApprovePurchaseOrders(dto));
    }

    @PostMapping("/import-bor")
    @ApiOperation("导入数据")
    @Override
    public JsonVO<String> importBor(@RequestParam("file") MultipartFile file) {
        return null;
    }

    @PostMapping("/export-bor")
    @ApiOperation("导出简单报表")
    @Override
    public ResponseEntity<byte[]> exportBor(@RequestBody List<String> pid) {
        return null;
    }
}
