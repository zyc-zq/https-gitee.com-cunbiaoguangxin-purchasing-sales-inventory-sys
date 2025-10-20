package com.zeroone.star.purchase.controller;

import com.zeroone.star.project.dto.j3.purchase.DetailPurchaseReturnFormExportDTO;
import com.zeroone.star.project.dto.j3.purchase.PurchaseReturnFormImportDTO;
import com.zeroone.star.project.dto.j3.purchase.SimplePurchaseReturnFormExportDTO;
import com.zeroone.star.project.j3.purchase.PurchaseReturnFormApis;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @Author: 小夏
 * @CreateTime: 2025-10-18
 * @Description: 采购退货单接口功能
 * @Version: 1.0
 */
@RestController
@RequestMapping("purchase-return-form")
@Api(tags = "采购管理-采购退货单")
public class PurchaseReturnFormController implements PurchaseReturnFormApis {
    @PostMapping("")
    @ApiOperation(value = "批量导入采购退货单")
    @ApiImplicitParam(name = "purchaseReturnFormImportDTO", value = "采购退货单导入数据对象", required = true, example = "{purchaseReturnFormImportDTO}")
    @Override
    public JsonVO<String> importPurchaseReturnForm(@RequestBody PurchaseReturnFormImportDTO purchaseReturnFormImportDTO) {
        return null;
    }

    @GetMapping("/simple")
    @ApiOperation(value = "批量导出采购退货单简单报表")
    @ApiImplicitParam(name = "ids", value = "导出采购退货单简单报表id列表", required = true, example = "[\"1\", \"2\"]")
    @Override
    public JsonVO<SimplePurchaseReturnFormExportDTO> exportSimplePurchaseReturnForm(List<String> ids) {
        return null;
    }

    @GetMapping("/detail")
    @ApiOperation(value = "批量导出采购退货单详细报表")
    @ApiImplicitParam(name = "ids", value = "导出采购退货单详细报表id列表", required = true, example = "[\"1\", \"2\"]")
    @Override
    public JsonVO<DetailPurchaseReturnFormExportDTO> exportDetailPurchaseReturnForm(List<String> ids) {
        return null;
    }
}
