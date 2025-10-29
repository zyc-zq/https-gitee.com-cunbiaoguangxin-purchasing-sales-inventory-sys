package com.zeroone.star.reportmanagement.controller.salesreport;

import cn.hutool.core.date.DateTime;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zeroone.star.project.components.easyexcel.EasyExcelComponent;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j5.fundreport.UnitArrearsReportDTO;
import com.zeroone.star.project.dto.j5.salesreport.SalesProfitDTO;
import com.zeroone.star.project.dto.j5.salesreport.SalesProfitDetailedDTO;
import com.zeroone.star.project.j5.salesreport.SalesProfitApi;
import com.zeroone.star.project.query.j5.salesreport.SalesQuery;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.reportmanagement.service.SalesProfitService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.io.ByteArrayOutputStream;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 销售利润表控制器类
 * @author 言语
 * @date 2025/10/20
 */
@RestController
@RequestMapping("/j5-reportmanagement/sales-profit")
@Api(tags = "销售利润表")
public class SalesProfitController implements SalesProfitApi {

    @Autowired
    private SalesProfitService salesProfitService;

    @GetMapping()
    @ApiOperation(value = "获取报表（条件+分页）")
    @Override
    public JsonVO<PageDTO<Object>> listSalesProfitForm(@Validated SalesQuery query) {
        return JsonVO.success(salesProfitService.query(query));
    }

    @Resource
    EasyExcelComponent excel;

    @SneakyThrows
    @GetMapping(value = "/export")
    @ApiOperation(value = "导出数据")
    @Override
    public ResponseEntity<byte[]> exportSalesProfitFormToExcel(@Validated SalesQuery query) {
        PageDTO<Object> pageDTO = salesProfitService.query(query);
        List<Object> rows = pageDTO.getRows();
        // 定义输出流
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        // 生成Excel
        if (query.getData().equals("隐藏明细") ) {
            List<SalesProfitDTO> dtoList = rows.stream()
                    .filter(obj -> obj instanceof SalesProfitDTO)
                    .map(obj -> (SalesProfitDTO) obj)
                    .collect(Collectors.toList());
            excel.export("采购订单汇总表", out, SalesProfitDTO.class, dtoList);
        }else if(query.getData().equals("显示明细")){
            List<SalesProfitDetailedDTO> dtoList = rows.stream()
                    .filter(obj -> obj instanceof SalesProfitDetailedDTO)
                    .map(obj -> (SalesProfitDetailedDTO) obj)
                    .collect(Collectors.toList());
            excel.export("采购订单汇总表", out, SalesProfitDetailedDTO.class, dtoList);
        }
        // 响应给前端
        HttpHeaders headers = new HttpHeaders();
        String filename = "rep-" + DateTime.now().toString("yyyyMMddHHmmssS") + ".xlsx";
        headers.setContentDispositionFormData("attachment", filename);
        headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
        ResponseEntity<byte[]> res = new ResponseEntity<>(out.toByteArray(), headers, HttpStatus.CREATED);
        out.close();
        return res;
    }
}
