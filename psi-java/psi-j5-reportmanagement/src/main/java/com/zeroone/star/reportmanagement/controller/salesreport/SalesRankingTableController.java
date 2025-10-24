package com.zeroone.star.reportmanagement.controller.salesreport;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j5.salesreport.SalesRankingTableDTO;
import com.zeroone.star.project.j5.salesreport.SalesRankingTableApi;
import com.zeroone.star.project.query.j5.salesreport.SalesRankingTableQury;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/j5-reportmanagement/sales-ranking-table")
@Api(tags = "销售排行表")
public class SalesRankingTableController implements SalesRankingTableApi {

    @GetMapping()
    @ApiOperation(value = "销售排行报表")
    @Override
    public JsonVO<PageDTO<SalesRankingTableDTO>> listSalesRankingTableDTO(SalesRankingTableQury query) {
        //查询数据


        return null;
    }

    @GetMapping(value = "/export",produces = "application/octet-stream")
    @ApiOperation(value = "导出销售排行报表为Excel")
    @Override
    public ResponseEntity<byte[]> exportListSalesRankingTableToExcel(SalesRankingTableQury query) {
        return null;
    }
}
