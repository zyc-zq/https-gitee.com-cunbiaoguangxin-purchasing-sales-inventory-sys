package com.zeroone.star.reportmanagement.controller.fundreport;


import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j5.fundreport.SupplierStatementMainDTO;
import com.zeroone.star.project.j5.fundreport.SupplierStatementApi;
import com.zeroone.star.project.query.j5.fundreport.SupplierStatementQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 供应商对账单控制器
 *
 * @author toexpl
 * @since 2025/10/21
 */

@RestController
@RequestMapping("/j5-reportmanagement/supplier-statement")
@Api(tags = "供应商对账单控制器")
public class SupplierStatementController implements SupplierStatementApi {


    /**
     * 供应商对账单信息查询
     * @param query
     * @return
     */
    @Override
    @ApiOperation(value = "供应商对账单查询信息")
    @GetMapping
    public JsonVO<PageDTO<SupplierStatementMainDTO>> SupplierStatementQueryBy(SupplierStatementQuery query) {
        return null;
    }

    /**
     * 供应商对账单导出
     * @param query
     * @return
     */
    @Override
    @ApiOperation(value = "供应商对账单导出")
    @GetMapping(value = "/export",produces = "application/octet-stream")
    public ResponseEntity<byte[]> SupplierStatementExport(SupplierStatementQuery query) {
        return null;
    }
}
