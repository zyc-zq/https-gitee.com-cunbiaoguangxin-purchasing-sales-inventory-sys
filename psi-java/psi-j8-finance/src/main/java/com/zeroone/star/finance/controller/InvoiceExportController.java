package com.zeroone.star.finance.controller;

import com.zeroone.star.project.dto.j8.finance.InvoiceExportResultDTO;
import com.zeroone.star.project.j8.finance.TradeInvoiceApis;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletResponse;


@RestController
@RequestMapping("/finance/invoice")
@Api(tags = "购销发票导出接口")
@RequiredArgsConstructor
public class InvoiceExportController implements TradeInvoiceApis {

    /**
     * 导出的购销的发票为excel
     * @param
     * @return JsonVO<InvoiceExportResultDTO> 导出的相关别的信息
     */
    @Override
    @ApiOperation("导出购销发票（Excel）")
    @GetMapping("/excel")
    public JsonVO<InvoiceExportResultDTO> exportExcel() {
        return null;
    }

    /**
     * 导出的购销发票为csv
     * @param
     * @return JsonVO<InvoiceExportResultDTO> 导出的相关别的信息
     */
    @Override
    @ApiOperation("导出购销发票（CSV）")
    @GetMapping("/CSV")
    public JsonVO<InvoiceExportResultDTO> exportCsv() {
        return null;
    }
}
