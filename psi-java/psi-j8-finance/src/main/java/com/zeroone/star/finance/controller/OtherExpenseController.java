package com.zeroone.star.finance.controller;

import com.zeroone.star.finance.service.impl.otherexpense.OtherExpenseServiceImpl;
import com.zeroone.star.project.j8.finance.OtherExpenseApis;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.SneakyThrows;
import org.apache.http.HttpResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;

@RestController
@RequestMapping("/finance/other/expense")
@Api(tags = "其它支出单接口")
public class OtherExpenseController implements OtherExpenseApis {

    @Resource
    private OtherExpenseServiceImpl otherExpenseService;

    @SneakyThrows
    @GetMapping(value = "/export", produces = "application/octet-stream")
    @ApiOperation(value = "导出其它支出单")
    @Override
    public ResponseEntity<byte[]> export(String date) {
        return otherExpenseService.export(date);
    }

    @Override
    @SneakyThrows
    @GetMapping(value = "/exportDetail", produces = "application/pdf")
    @ApiOperation(value = "导出其它支出单明细")
    public ResponseEntity<byte[]> exportDetail(String date) {
        return otherExpenseService.exportDetail(date);
    }


}
