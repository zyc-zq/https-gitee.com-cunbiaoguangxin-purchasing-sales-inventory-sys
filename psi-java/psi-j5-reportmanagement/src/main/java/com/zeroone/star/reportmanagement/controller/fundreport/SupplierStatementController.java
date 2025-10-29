package com.zeroone.star.reportmanagement.controller.fundreport;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zeroone.star.project.components.easyexcel.EasyExcelComponent;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j5.fundreport.SupplierStatementMainDTO;
import com.zeroone.star.project.j5.fundreport.SupplierStatementApi;
import com.zeroone.star.project.query.j5.fundreport.SupplierStatementQuery;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.reportmanagement.service.SupplierStatementService;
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

import javax.annotation.Resource;
import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * 供应商对账单控制器
 *
 * @author toexpl
 * @since 2025/10/21
 */

@RestController
@RequestMapping("/j5-reportmanagement/supplier-statement")
@Api(tags = "供应商对账单")
public class SupplierStatementController implements SupplierStatementApi {

    @Autowired
    SupplierStatementService supplierStatementService;
    @Resource
    EasyExcelComponent easyExcelComponent;

    /**
     * 供应商对账单信息查询
     * @param query
     * @return
     */
    @Override
    @ApiOperation(value = "供应商对账单查询信息")
    @GetMapping
    public JsonVO<PageDTO<SupplierStatementMainDTO>> supplierStatementQueryBy(SupplierStatementQuery query) {

        Page<SupplierStatementMainDTO> page=supplierStatementService.listSupplierStatement(query);

        PageDTO<SupplierStatementMainDTO> pageDTO=PageDTO.create(page);

        return JsonVO.success(pageDTO);
    }

    /**
     * 供应商对账单导出
     * @param query
     * @return
     */
    @SneakyThrows
    @Override
    @ApiOperation(value = "供应商对账单导出")
    @GetMapping(value = "/export",produces = "application/octet-stream")
    public ResponseEntity<byte[]> supplierStatementExport(SupplierStatementQuery query) {

        ByteArrayOutputStream outputStream=new ByteArrayOutputStream();

        List<SupplierStatementMainDTO> list=supplierStatementService.exportSupplierStatement(query);

        easyExcelComponent.export("客户对账单",outputStream,SupplierStatementMainDTO.class,list);

        HttpHeaders headers=new HttpHeaders();
        String fileName= URLEncoder.encode("sup"+ LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"))+".xlsx",
                StandardCharsets.UTF_8.name());
        headers.setContentDispositionFormData("attachment",fileName);
        headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);

        return new  ResponseEntity<>(outputStream.toByteArray(),headers, HttpStatus.OK);
    }
}
