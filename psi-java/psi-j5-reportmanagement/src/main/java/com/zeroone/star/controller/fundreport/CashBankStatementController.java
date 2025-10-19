package com.zeroone.star.controller.fundreport;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j5.fundreport.CashBankStatementDTO;
import com.zeroone.star.project.j5.fundreport.CashBankStatementApi;
import com.zeroone.star.project.j5.fundreport.FundReportApi;
import com.zeroone.star.project.query.j5.fundreport.CashBankStatementQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 现金银行报表控制器类
 */
@RestController
@RequestMapping("/j5-reportmanagement/cash-bank-statement")
@Api(tags = "现金银行")
public class CashBankStatementController implements CashBankStatementApi {


    @GetMapping()
    @ApiOperation(value = "查询现金银行报表")
    @Override
    public JsonVO<PageDTO<CashBankStatementDTO>> listCashBankStatement(CashBankStatementQuery query) {
        return null;
    }

    @GetMapping()
    @ApiOperation(value = "导出现金银行报表为Excel")
    @Override
    public ResponseEntity<byte[]> exportCashBankStatementToExcel(CashBankStatementQuery query) {
        return null;
    }
}
