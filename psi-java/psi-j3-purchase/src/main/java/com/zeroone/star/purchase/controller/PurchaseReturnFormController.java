package com.zeroone.star.purchase.controller;

import com.zeroone.star.project.dto.j3.purchase.BreAuditDTO;
import com.zeroone.star.project.dto.j3.purchase.BreDTO;
import com.zeroone.star.project.dto.j3.purchase.BreInfoDTO;
import com.zeroone.star.project.j3.purchase.PurchaseReturnFormApis;
import com.zeroone.star.project.query.j3.purchase.BreAuditQuery;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.project.vo.j3.purchase.BatchOperateResultVO;
import com.zeroone.star.project.vo.j3.purchase.ImportResultVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiOperation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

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

    @PostMapping("/audit")
    @ApiOperation(value = "批量审核")
    @ApiImplicitParam(name = "breAuditDTO", value = "采购退货单审核DTO", required = true)
    @Override
    public JsonVO<BatchOperateResultVO> approve(BreAuditDTO breAuditDTO) {
        return null;
    }

    @PostMapping("/unaudit")
    @ApiOperation(value = "批量反审核")
    @ApiImplicitParam(name = "breAuditDTO", value = "采购退货单审核DTO", required = true)
    @Override
    public JsonVO<BatchOperateResultVO> unapprove(BreAuditDTO breAuditDTO) {
        return null;
    }

    @PostMapping("/import")
    @ApiOperation(value = "导入数据")
    @Override
    public JsonVO<ImportResultVO> importData(@RequestParam("file") MultipartFile file, BreAuditQuery query) {
        return null;
    }

    @GetMapping("/bre-export")
    @ApiOperation(value = "导出简单报表")
    @ApiImplicitParam(name = "breDTOList", value = "导出采购退货单简单报表列表", required = true)
    @Override
    public ResponseEntity<byte[]> exportBre(List<BreDTO> breDTOList) {
        return null;
    }

    @GetMapping("/breInfo-export")
    @ApiOperation(value = "导出详细报表")
    @ApiImplicitParam(name = "breInfoDTOList", value = "导出采购退货单详细报表列表", required = true)
    @Override
    public ResponseEntity<byte[]> exportBreInfo(List<BreInfoDTO> breInfoDTOList) {
        return null;
    }
}
