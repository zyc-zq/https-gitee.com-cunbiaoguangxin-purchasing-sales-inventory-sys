package com.zeroone.star.controller.fundreport;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j5.fundreport.CashBankStatementDTO;
import com.zeroone.star.project.j5.fundreport.DetailedListOfAccountsReceivableApi;
import com.zeroone.star.project.query.j5.fundreport.CashBankStatementQuery;
import com.zeroone.star.project.query.j5.fundreport.DetailedListOfAccountsReceivableQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 应收账款明细表控制器类
 */
@RestController
@RequestMapping("/j5-reportmanagement/detailed-list-of-accounts-receivable")
@Api(tags = "应收账款明细")
public class DetailedListOfAccountsReceivableController implements DetailedListOfAccountsReceivableApi {

    @GetMapping()
    @ApiOperation(value = "查询应收账款明细表")
    @Override
    public JsonVO<PageDTO<CashBankStatementDTO>> listDetailedListOfAccountsReceivable(DetailedListOfAccountsReceivableQuery query) {
        return null;
    }

    @GetMapping()
    @ApiOperation(value = "导出应收账款明细表为Excel")
    @Override
    public ResponseEntity<byte[]> exportDetailedListOfAccountsReceivableToExcel(DetailedListOfAccountsReceivableQuery query) {
        return null;
    }
}
