package com.zeroone.star.reportmanagement.controller.fundreport;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j5.fundreport.DetailedAccountPayableStatementDTO;
import com.zeroone.star.project.dto.j5.fundreport.OtherIncomeExpenditureDetailDTO;
import com.zeroone.star.project.j5.fundreport.DetailedAccountPayableStatementApi;
import com.zeroone.star.project.j5.fundreport.OtherIncomeExpenditureDetailApi;
import com.zeroone.star.project.query.j5.fundreport.DetailedAccountPayableStatementQuery;
import com.zeroone.star.project.query.j5.fundreport.OtherIncomeExpenditureQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 其他收支明细表控制器类
 */
@RestController
@RequestMapping("/j5-reportmanagement/other-income-expenditure")
@Api(tags = "其他收支明细表")
public class OtherIncomeExpenditureDetailController implements OtherIncomeExpenditureDetailApi {

    @GetMapping("/query")
    @ApiOperation(value = "查询其他收支明细表")
    @Override
    public JsonVO<PageDTO<OtherIncomeExpenditureDetailDTO>> listOtherIncomeExpenditureDetail(OtherIncomeExpenditureQuery query) {
        return null;
    }

    @GetMapping("/export")
    @ApiOperation(value = "导出其他收支明细表为Excel")
    @Override
    public ResponseEntity<byte[]> exportOtherIncomeExpenditureDetailToExcel(OtherIncomeExpenditureQuery query) {
        return null;
    }
}
