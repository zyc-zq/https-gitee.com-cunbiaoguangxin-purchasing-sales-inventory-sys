package com.zeroone.star.finance.controller;


import com.zeroone.star.project.dto.j8.finance.OtherIncomeCheckOrUncheckDTO;
import com.zeroone.star.project.dto.j8.finance.OtherIncomeExportSimpleReportDTO;

import com.zeroone.star.project.j8.finance.OtherIncomeApis;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/excel")
@Api(tags="导出简单表")
public class OtherIncomeExportSimpleReportController implements OtherIncomeApis {

//    @GetMapping("/export/simple")
//    @ApiOperation(value = "导出其他收入单简单报表Excel")
//    @Override
//    public JsonVO<byte[]> exportSimpleReportExcel() {
//        return null;
//    }
//
//    @GetMapping("/export/detail")
//    @ApiOperation(value = "导出其他收入复杂报表Excel")
//    @Override
//    public JsonVO<byte[]> exportDetailedReportExcel() {
//        return null;
//    }


    @GetMapping("/export/simple")
    @ApiOperation(value = "导出其他收入单简单报表Excel")
    @Override
    public ResponseEntity<byte[]> exportSimpleReportExcel() {
        return null;
    }


    @GetMapping("/export/detail")
    @ApiOperation(value = "导出其他收入复杂报表Excel")
    @Override
    public ResponseEntity<byte[]> exportDetailedReportExcel() {
        return null;
    }


    @GetMapping("/approveOrRevokeApproval")
    @ApiOperation(value = "审核或反审核")
    @Override
    public JsonVO<OtherIncomeCheckOrUncheckDTO> ApproveOrRevokeApproval() {
        return null;
    }


//    //自己原本写的错误用法
//    @GetMapping
//    @ApiOperation(value="导出简单的excel")
//    @Override
//    public JsonVO<OtherIncomeExportSimpleReportDTO> getEasyExcel() {
//        return null;
//    }


}
