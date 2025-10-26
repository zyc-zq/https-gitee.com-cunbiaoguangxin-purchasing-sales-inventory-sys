package com.zeroone.star.reportmanagement.controller.salesreport;
import cn.hutool.core.date.DateTime;
import com.zeroone.star.project.components.easyexcel.EasyExcelComponent;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j5.salesreport.SalesRankingTableDTO;
import com.zeroone.star.project.j5.salesreport.SalesRankingTableApi;
import com.zeroone.star.project.query.j5.salesreport.SalesRankingTableQury;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.reportmanagement.service.salesreport.SalesRankingTableService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.ByteArrayOutputStream;
import java.util.List;

@RestController
@RequestMapping("/j5-reportmanagement/sales-ranking-table")
@Api(tags = "销售排行表")
public class SalesRankingTableController implements SalesRankingTableApi {
    @Autowired
    private SalesRankingTableService salesRankingTableService;

    @Autowired
    private EasyExcelComponent excelUtiles;

    @GetMapping()
    @ApiOperation(value = "销售排行报表")
    @Override
    public JsonVO<PageDTO<SalesRankingTableDTO>> listSalesRankingTableDTO(SalesRankingTableQury query) {

        PageDTO<SalesRankingTableDTO> salesRankingTableDTOPage = salesRankingTableService.listSalesRankingTable(query);

        return JsonVO.success(salesRankingTableDTOPage);
    }



    @GetMapping(value = "/export",produces = "application/octet-stream")
    @ApiOperation(value = "导出销售排行报表为Excel")
    @Override
    public ResponseEntity<byte[]> exportListSalesRankingTableToExcel(SalesRankingTableQury query) {
        PageDTO<SalesRankingTableDTO> salesRankingTableDTOPage = salesRankingTableService.listSalesRankingTable(query);
        List<SalesRankingTableDTO> salesRankingTableDTOPageRows = salesRankingTableDTOPage.getRows();

        ByteArrayOutputStream outStream = new ByteArrayOutputStream();
        // 生成Excel
        try {
            excelUtiles.export("销售排行表",outStream,SalesRankingTableDTO.class,salesRankingTableDTOPageRows);
        }catch (Exception e){
            e.printStackTrace();
        }

        HttpHeaders headers = new HttpHeaders();
        String filename = "salesRanking-" + DateTime.now().toString("yyyyMMddHHmmssS") + ".xlsx";
        headers.setContentDispositionFormData("attachment", filename);
        headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
        return  new ResponseEntity<>(outStream.toByteArray(), headers, HttpStatus.CREATED);
    }


}
