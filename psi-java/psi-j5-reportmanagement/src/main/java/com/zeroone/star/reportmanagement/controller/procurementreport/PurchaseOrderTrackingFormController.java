package com.zeroone.star.reportmanagement.controller.procurementreport;

import cn.hutool.core.date.DateTime;
import com.zeroone.star.project.components.easyexcel.EasyExcelComponent;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j5.procurementreport.PurchaseOrderTrackingFormDTO;
import com.zeroone.star.project.j5.procurementreport.PurchaseOrderTrackingFormApi;
import com.zeroone.star.project.query.j5.procurementreport.PurchaseOrderTrackingFormQuery;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.reportmanagement.entity.PurchaseOrderTrackingFormExcel;
import com.zeroone.star.reportmanagement.service.PurchaseOrderTrackingFormService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import springfox.documentation.spring.web.json.Json;

import javax.annotation.Resource;
import javax.validation.Valid;
import javax.validation.groups.Default;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * 采购订单跟踪表控制器类
 * @author yu
 * @date 2025/10/18
 */
@RestController
@RequestMapping("/j5-reportmanagement/purchase-order-tracking-form")
@Api(tags = "采购订单跟踪表")
public class PurchaseOrderTrackingFormController implements PurchaseOrderTrackingFormApi {

    @Autowired
    PurchaseOrderTrackingFormService service;

    @GetMapping()
    @ApiOperation(value = "获取报表（条件+分页）")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "pageIndex", value = "查询页码", example = "1",
                    required = true, dataType = "long", paramType = "query"),
            @ApiImplicitParam(name = "pageSize", value = "查询条数", example = "10",
                    required = true, dataType = "long", paramType = "query")
    })
    @Override
    public JsonVO<PageDTO<PurchaseOrderTrackingFormDTO>> listPurchaseOrderTrackingForm(
            @Validated PurchaseOrderTrackingFormQuery query
    ){
        PageDTO<PurchaseOrderTrackingFormDTO> dtoPageDTO = service.listPurchaseOrderTrackingForm(query);
        if (query.getBegintime() != null && query.getEndtime() != null &&
            query.getBegintime().isAfter(query.getEndtime())){
            return JsonVO.fail(null);
        }
        return JsonVO.success(dtoPageDTO);
    }

    @Resource
    EasyExcelComponent excel;

    @GetMapping(value = "/export", produces = "application/octet-stream")
    @ApiOperation(value = "导出数据")
    @Override
    public ResponseEntity<byte[]> exportPurchaseOrderTrackingFormToExcel(
            PurchaseOrderTrackingFormQuery query
    ) {
        List<PurchaseOrderTrackingFormDTO> listAllForExport = service.listAllForExport(query);
        List<PurchaseOrderTrackingFormExcel> excelDtos = new ArrayList<>(listAllForExport.size());
        for (PurchaseOrderTrackingFormDTO dto : listAllForExport) {
            PurchaseOrderTrackingFormExcel formExcel = new PurchaseOrderTrackingFormExcel();
            BeanUtils.copyProperties(dto,formExcel);
            excelDtos.add(formExcel);
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            excel.export("采购订单跟踪表",byteArrayOutputStream, PurchaseOrderTrackingFormExcel.class,excelDtos);
            HttpHeaders headers = new HttpHeaders();
            String filename = "rep-" + DateTime.now().toString("yyyyMMddHHmmssS") + ".xlsx";
            headers.setContentDispositionFormData("attachment", filename);
            headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
            ResponseEntity<byte[]> res = new ResponseEntity<>(byteArrayOutputStream.toByteArray(), headers, HttpStatus.CREATED);
            byteArrayOutputStream.close();
            return res;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

}
