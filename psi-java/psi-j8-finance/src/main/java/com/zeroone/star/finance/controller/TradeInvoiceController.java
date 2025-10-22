package com.zeroone.star.finance.controller;

import com.zeroone.star.project.j8.finance.TradeInvoiceApis;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiOperation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/invoice")
@Api(tags = "资金-购销发票")
public class TradeInvoiceController implements TradeInvoiceApis {

    /**
     * 导出购销发票报表
     * @return
     */
    @Override
    @GetMapping
    @ApiOperation("导出购销发票报表")
    //TODO ()里面参数的Query等待写查询的人给的补充
    public ResponseEntity<byte[]> exportInvoiceExcel() {
        return null;
    }
}
