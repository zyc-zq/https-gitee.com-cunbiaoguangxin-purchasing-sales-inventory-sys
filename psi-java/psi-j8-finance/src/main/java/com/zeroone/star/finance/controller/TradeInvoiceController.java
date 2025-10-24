package com.zeroone.star.finance.controller;

import com.zeroone.star.project.dto.j8.finance.PurchaseSaleInvoiceDTO;
import com.zeroone.star.project.j8.finance.TradeInvoiceApis;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
@RequestMapping("/finance/invoice")
@Api(tags = "购销发票导出接口")
@RequiredArgsConstructor
public class TradeInvoiceController implements TradeInvoiceApis {

    @Override
    public JsonVO<List<PurchaseSaleInvoiceDTO>> listPurchaseSaleInvoices(String documentType, String organization, String businessUnit) {
        return null;
    }

    /**
     * 导出的购销的发票为excel
     *
     * @param
     * @return JsonVO<byte [ ]> 报表下载的路径
     */
    @Override
    @ApiOperation("导出购销发票（Excel）")
    @GetMapping(value = "/export/excel", produces = "application/octet-stream")
    public JsonVO<byte[]> exportExcel() {
        return null;
    }

    /**
     * 导出的购销发票为csv
     *
     * @param
     * @return JsonVO<byte [ ]> 报表下载的路径
     */
    @Override
    @ApiOperation("导出购销发票（CSV）")
    @GetMapping(value = "/export/CSV", produces = "application/octet-stream")
    public JsonVO<byte[]> exportCsv() {
        return null;
    }
}
