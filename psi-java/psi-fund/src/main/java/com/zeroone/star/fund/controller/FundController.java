package com.zeroone.star.fund.controller;

import com.zeroone.star.project.components.easyexcel.EasyExcelComponent;
import com.zeroone.star.project.j4.FundApis;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.SneakyThrows;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;

@RestController
@RequestMapping("/fund")
@Api(tags = "资金管理")
public class FundController implements FundApis {

    @GetMapping(value = "/exportSimpleFund",produces = "application/json")
    @SneakyThrows
    @ApiOperation("导出简单销售退货单")
    public JsonVO<String> exportSimpleFund() {
        return null;
    }

    @PostMapping("/importFund")
    @SneakyThrows
    @ApiOperation("导入销售退货单")
    public ResponseEntity<String> importFund(@ApiParam("导入退货单文件") MultipartFile file) {
        return null;
    }

    @GetMapping(value = "/exportDetailFund",produces = "application/json")
    @SneakyThrows
    @ApiOperation("导出销售详细退货单")
    public JsonVO<String> exportDetailFund() {
        return null;
    }
}
