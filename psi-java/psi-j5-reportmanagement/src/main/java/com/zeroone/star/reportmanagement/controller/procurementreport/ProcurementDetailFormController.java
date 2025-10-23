package com.zeroone.star.reportmanagement.controller.procurementreport;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j5.procurementreport.ProcurementDetailFromDTO;
import com.zeroone.star.project.query.j5.procurementreport.ProcurementDetailFormQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * <p>
 * 采购明细表
 * </p>
 *
 * @author chuming_7
 * @since 2025-10-21
 */
@Api(tags = "采购明细")
@RequestMapping("/j5-reportmanagement/procurement-detail-form")
@RestController
public class ProcurementDetailFormController {
    @GetMapping("/query")
    @ApiOperation("查询采购明细表")
    JsonVO<PageDTO<ProcurementDetailFromDTO>> listProcurementDetailForm(ProcurementDetailFormQuery query){
        return null;
    }

    @GetMapping("/export")
    @ApiOperation("导出采购明细表")
    public ResponseEntity<byte[]> exportProcurementDetailFormToExcel(ProcurementDetailFormQuery query){
        return null;
    }
}
