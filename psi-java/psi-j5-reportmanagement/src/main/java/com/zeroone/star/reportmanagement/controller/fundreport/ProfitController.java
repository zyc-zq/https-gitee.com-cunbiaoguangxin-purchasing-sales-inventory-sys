package com.zeroone.star.reportmanagement.controller.fundreport;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j5.fundreport.ProfitReportDTO;
import com.zeroone.star.project.j5.fundreport.ProfitApi;
import com.zeroone.star.project.query.j5.fundreport.ProfitQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/j5-reportmanagement/profit")
@Api(tags = "利润表")
public class ProfitController implements ProfitApi {

    @GetMapping
    @ApiOperation(value = "查询利润表信息")
    @Override
    public JsonVO<PageDTO<ProfitReportDTO>> listProfitReportForm(ProfitQuery query) {
        return null;
    }

    @GetMapping("/export")
    @ApiOperation(value = "导出利润表信息到Excel")
    @Override
    public ResponseEntity<byte[]> exportProfitReportToExcel(ProfitQuery query) {
        return null;
    }
}
