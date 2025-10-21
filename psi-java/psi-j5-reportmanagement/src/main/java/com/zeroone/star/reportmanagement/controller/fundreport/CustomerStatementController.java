package com.zeroone.star.reportmanagement.controller.fundreport;


import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j5.fundreport.CustomerStatementMainDTO;
import com.zeroone.star.project.j5.fundreport.CustomerStatementApi;
import com.zeroone.star.project.query.j5.fundreport.CustomerStatementQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 客户对账单控制器
 *
 * @author toexpl
 * @since 2025/10/21
 */

@RestController
@RequestMapping("/j5-reportmanagement/customer-statement")
@Api(tags = "客户对账单控制器")
public class CustomerStatementController implements CustomerStatementApi {

    /**
     * 客户对账单信息查询
     * @param query
     * @return
     */
    @Override
    @ApiOperation(value = "客户对账单信息查询")
    @GetMapping
    public JsonVO<PageDTO<CustomerStatementMainDTO>> CustomerStatementQueryBy(CustomerStatementQuery query) {
        return null;
    }

    /**
     * 客户对账单导出
     * @param query
     * @return
     */
    @Override
    @GetMapping(value = "/export",produces = "application/octet-stream")
    @ApiOperation(value = "客户对账单导出Excel")
    public ResponseEntity<byte[]> CustomerStatementExport(CustomerStatementQuery query) {
        return null;
    }
}
