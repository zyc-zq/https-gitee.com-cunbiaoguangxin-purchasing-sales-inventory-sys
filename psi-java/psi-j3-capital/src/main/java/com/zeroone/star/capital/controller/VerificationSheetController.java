package com.zeroone.star.capital.controller;

import com.zeroone.star.project.dto.j3.capital.BillDTO;
import com.zeroone.star.project.dto.j3.capital.BillInfoDTO;
import com.zeroone.star.project.j3.capital.VerificationSheetApis;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @Author: 小夏
 * @CreateTime: 2025-10-18
 * @Description: 核销单接口功能
 * @Version: 1.0
 */
@RestController
@RequestMapping("verification-sheet")
@Api(tags = "资金管理-核销单")
public class VerificationSheetController implements VerificationSheetApis {

    @PostMapping("/export-billInfo")
    @ApiOperation("导出简单报表")
    @Override
    public ResponseEntity<byte[]> exportBillInfo(@RequestBody List<BillInfoDTO> billInfoDTOList) {
        return null;
    }


    @PostMapping("/export-bill")
    @ApiOperation("导出详细报表")
    @Override
    public ResponseEntity<byte[]> exportBill(@RequestBody List<BillDTO> billDTOList) {
        return null;
    }
}
