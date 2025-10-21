package com.zeroone.star.reportmanagement.controller.fundreport;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j5.fundreport.CashBankStatementDTO;
import com.zeroone.star.project.dto.j5.fundreport.DetailedAccountPayableStatementDTO;
import com.zeroone.star.project.j5.fundreport.DetailedAccountPayableStatementApi;
import com.zeroone.star.project.query.j5.fundreport.DetailedAccountPayableStatementQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 应付款明细表控制器类
 */
@RestController
@RequestMapping("/j5-reportmanagement/detailed-account-payable-statement")
@Api(tags = "应付款明细表")
public class DetailedListOfAccountsPayableController implements DetailedAccountPayableStatementApi {

    @GetMapping("/query")
    @ApiOperation(value = "查询应付款明细表")
    @Override
    public JsonVO<PageDTO<DetailedAccountPayableStatementDTO>> listDetailedAccountPayableStatement(DetailedAccountPayableStatementQuery query) {
        return null;
    }

    @GetMapping("/export")
    @ApiOperation(value = "导出应付款明细表为Excel")
    @Override
    public ResponseEntity<byte[]> exportDetailedAccountPayableStatementToExcel(DetailedAccountPayableStatementQuery query) {
        return null;
    }
}
