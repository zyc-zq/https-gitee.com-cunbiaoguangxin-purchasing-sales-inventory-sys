package com.zeroone.star.purchase.controller;

import com.zeroone.star.project.dto.j3.purchase.BorDTO;
import com.zeroone.star.project.j3.purchase.PurchaseOrderApis;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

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

    @PostMapping("/import-bor")
    @ApiOperation("导入数据")
    @Override
    public JsonVO<String> importBor(MultipartFile file) {
        return null;
    }

    @GetMapping("/export-bor")
    @ApiOperation("导出简单报表")
    @Override
    public ResponseEntity<byte[]> exportBor(List<BorDTO> borDTOList) {
        return null;
    }
}
