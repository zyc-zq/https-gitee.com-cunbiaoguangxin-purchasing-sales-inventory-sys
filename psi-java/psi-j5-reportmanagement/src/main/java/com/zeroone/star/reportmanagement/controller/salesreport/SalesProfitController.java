package com.zeroone.star.reportmanagement.controller.salesreport;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j5.salesreport.SalesProfitDTO;
import com.zeroone.star.project.j5.salesreport.SalesProfitApi;
import com.zeroone.star.project.query.j5.salesreport.SalesQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 销售利润表控制器类
 * @author 言语
 * @date 2025/10/20
 */
@RestController
@RequestMapping("/j5-reportmanagement/sales-profit")
@Api(tags = "销售利润表")
public class SalesProfitController implements SalesProfitApi {


    @GetMapping()
    @ApiOperation(value = "查询销售利润表")
    @Override
    public JsonVO<PageDTO<SalesProfitDTO>> listSalesProfitForm(SalesQuery query) {
        return null;
    }

    @GetMapping(value = "/export")
    @ApiOperation(value = "导出销售利润表为Excel")
    @Override
    public ResponseEntity<byte[]> exportSalesProfitFormToExcel(SalesQuery query) {
        return null;
    }
}
