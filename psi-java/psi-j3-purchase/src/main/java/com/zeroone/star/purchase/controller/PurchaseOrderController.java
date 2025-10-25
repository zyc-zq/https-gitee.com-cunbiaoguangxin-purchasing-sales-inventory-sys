package com.zeroone.star.purchase.controller;


import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j3.purchase.*;
import com.zeroone.star.project.j3.purchase.PurchaseOrderApis;

import com.zeroone.star.project.query.j3.purchase.PurchaseOrderQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;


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


    /**
     * 新增采购订单
     * @param purchaseOrderAddDTO 采购订单数据
     * @return 新增结果
     */
    @PostMapping("add")
    @ApiOperation("新增采购订单")
    public JsonVO<String> addPurchaseOrder(@RequestBody PurchaseOrderAddDTO purchaseOrderAddDTO) {
        return null;
    }

    /**
     * 修改采购订单
     * @param purchaseOrderUpdateDTO 采购订单数据
     * @return 修改结果
     */
    @ApiOperation("修改采购订单")
    @PutMapping("update")
    public JsonVO<String> updatePurchaseOrder(@RequestBody PurchaseOrderUpdateDTO purchaseOrderUpdateDTO) {
        return null;
    }

    /**
     * 删除采购订单
     * @param ids 采购订单ID
     * @return 删除结果
     */
    @ApiOperation("删除采购订单")
    @DeleteMapping("delete")
    public JsonVO<String> deletePurchaseOrder(@RequestBody List<String> ids) {
        return null;
    }
    @ApiOperation("导出采购订单详细报表")
    @GetMapping("/export/detail")
    @Override
    public ResponseEntity<byte[]> exportPurchaseOrderDetailReport(@RequestBody List<String> ids) {
        return null;
    }

    @GetMapping("list")
    @ApiOperation("获取采购订单列表(条件+分页)")
    @Override
    public JsonVO<PageDTO<PurchaseOrderListDTO>> listPurchaseOrders(@Validated PurchaseOrderQuery query) {
        return null;
    }

    @GetMapping("/detail")
    @ApiOperation("获取指定采购订单详情")
    @Override
    public JsonVO<PurchaseOrderDetailDTO> getDetailPurchaseOrder(@NotBlank(message = "采购订单ID不能为空") String id) {
        return null;
    }

    @GetMapping("/generate-purchaseData")
    @ApiOperation("获取生成采购单数据")
    @Override
    public JsonVO<PurchaseNoteGenerateDataDTO> generatePurchaseData(@Validated PurchaseNoteGenerateDataDTO dto) {
        return null;
    }

    @PutMapping("/audit")
    @ApiOperation("审核/反审核(支持批量)")
    @Override
    public JsonVO<String> batchApprovePurchaseOrders(@RequestBody @NotEmpty(message = "审核ID列表不能为空")
        List<@NotNull(message = "ID不能为null") Long> parm) {
        return null;
    }

    @PostMapping("/import-bor")
    @ApiOperation("导入数据")
    @Override
    public JsonVO<String> importBor(MultipartFile file) {
        return null;
    }


    @PostMapping("/export-bor")
    @ApiOperation("导出简单报表")
    @Override
    public ResponseEntity<byte[]> exportBor(@RequestBody List<PurchaseOrderBorDTO> borDTOList) {
        return null;
    }
}
