package com.zeroone.star.purchase.controller;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j3.purchase.PurchaseNoteInfoDTO;
import com.zeroone.star.project.dto.j3.purchase.PurchaseNoteListDTO;
import com.zeroone.star.project.j3.purchase.PurchaseNoteApis;
import com.zeroone.star.project.query.j3.purchase.PurchaseNoteQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * @Author: 小夏
 * @CreateTime: 2025-10-18
 * @Description: 采购单接口功能
 * @Version: 1.0
 */
@RestController
@RequestMapping("purchase-note")
@Api(tags = "采购管理-采购单")
public class PurchaseNoteController implements PurchaseNoteApis {

    @ApiOperation("获取采购单列表")
    @GetMapping("/list")
    public JsonVO<PageDTO<PurchaseNoteListDTO>> listPurchaseNote(PurchaseNoteQuery query) {
        return null;
    }

    @ApiOperation("获取采购单详情")
    @GetMapping("/info")
    public JsonVO<PurchaseNoteInfoDTO> getPurchaseNoteInfo(String id) {
        return null;
    }

    @ApiOperation("批量取消审核")
    @PutMapping("/unaudit")
    public JsonVO<String> unAuditPurchaseBath(List<String> ids) {
        return null;
    }

    @ApiOperation("导入采购单")
    @PostMapping("/import")
    public JsonVO<String> importData(MultipartFile excelFile) {
        return null;
    }


    @ApiOperation("批量导出采购单简或详细易报表")
    @GetMapping("/export/{method}")
    public ResponseEntity<byte[]> exportPurchaseNoteSimpleReport(List<String> ids) {
        return null;
    }
}
