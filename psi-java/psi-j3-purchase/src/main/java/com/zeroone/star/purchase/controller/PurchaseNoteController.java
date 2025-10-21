package com.zeroone.star.purchase.controller;

import com.zeroone.star.project.j3.purchase.PurchaseNoteApis;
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

    @ApiOperation(value = "批量审核或取消审核")
    @PostMapping("/examine")
    public JsonVO<String> examineBatchOrNot(@RequestBody List<String> ids) {
        return null;
    }

    @ApiOperation("导入采购单")
    @PostMapping("/import")
    public JsonVO<String> importPurchaseNote(MultipartFile excelFile) {
        return null;
    }


    @ApiOperation("批量导出采购单简易报表")
    @GetMapping("/export/simple")
    public ResponseEntity<byte[]> exportPurchaseNoteSimpleReport(@RequestBody List<String> ids) {
        return null;
    }
}
