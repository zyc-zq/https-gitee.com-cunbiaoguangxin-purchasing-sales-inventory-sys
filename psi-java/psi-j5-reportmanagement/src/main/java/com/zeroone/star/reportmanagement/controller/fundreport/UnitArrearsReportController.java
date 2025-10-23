package com.zeroone.star.reportmanagement.controller.fundreport;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.j5.fundreport.UnitArrearsReportApi;
import com.zeroone.star.project.query.j5.fundreport.UnitArrearsQuery;
import com.zeroone.star.project.dto.j5.fundreport.UnitArrearsReportDTO;
import com.zeroone.star.project.query.j5.fundreport.UnitReceiptQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 往来单位欠款表控制器类
 * @author 言语
 * @date 2025/10/20
 */
@RestController
@RequestMapping("/j5-reportmanagement/unit-arrears-report-form")
@Api(tags = "往来单位欠款表")
public class UnitArrearsReportController implements UnitArrearsReportApi {


    @GetMapping()
    @ApiOperation(value = "查询往来单位欠款表")
    @Override
    public JsonVO<PageDTO<UnitArrearsReportDTO>> listUnitArrearsReportForm(UnitArrearsQuery queryA, UnitReceiptQuery queryR) {
        return null;
    }

    @GetMapping(value = "/export")
    @ApiOperation(value = "导出采购订单跟踪表为Excel")
    @Override
    public ResponseEntity<byte[]> exportUnitArrearsReportFormToExcel(UnitArrearsQuery queryA, UnitReceiptQuery queryR) {
        return null;
    }
}
