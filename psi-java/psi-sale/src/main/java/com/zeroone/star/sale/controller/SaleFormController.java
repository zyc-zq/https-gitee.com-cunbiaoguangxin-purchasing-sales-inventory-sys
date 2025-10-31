package com.zeroone.star.sale.controller;

import com.zeroone.star.project.dto.j4.sale.SaleDTO;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j4.sale.SaleDetailDTO;
import com.zeroone.star.project.dto.j4.sale.SaleListDTO;
import com.zeroone.star.project.dto.j4.sale.SaleReturnGenerateDTO;
import com.zeroone.star.project.j4.SaleFormApis;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.project.query.j4.sale.SaleQuery;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.sale.service.SaleFormService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.format.annotation.DateTimeFormat;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import com.zeroone.star.project.j4.SaleFormApis;
import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * <p>
 * 描述：销售管理-销售单控制器类
 * </p>
 * <p>版权：&copy;01星球</p>
 * <p>地址：01星球总部</p>
 * @author 阿伟学长
 * @version 1.0.0
 */
@RestController
@RequestMapping("/sale/form")
@Api(tags = "销售单")
@Validated
public class SaleFormController implements SaleFormApis {

    @Resource
    private SaleFormService saleFormService;

    @GetMapping("/getSaleList")
    @ApiOperation(value = "获取销售单列表（条件+分页）")
    @Override
    public JsonVO<PageDTO<SaleListDTO>> getSaleList(
            @ApiParam(value = "查询参数") SaleQuery query) { // 移除 @Valid
        return saleFormService.getSaleList(query);
    }
    /**
     * 新增销售单
     * */
    @PostMapping("/addSale")
    @ApiOperation(value = "新增销售单")
    @Override
    public JsonVO<SaleDTO> addSale(
            @ApiParam(value = "销售单数据 包含主表和详情表")
            @RequestBody SaleDTO saleDTO) {
        return null;
    }
    @GetMapping(value = "/export-simple",produces = "application/octet-stream")
    @ApiOperation(value = "导出销售单简单报表")
    @Override
    public ResponseEntity<byte[]> exportSimpleSaleForm(
            @ApiParam(value = "销售单ID列表",required = true,example = "1,2,3") List<String> ids) {
        return null;
    }

    @GetMapping(value = "/export-detail", produces = "application/octet-stream")
    @ApiOperation(value = "导出销售单详情报表")
    @Override
    public ResponseEntity<byte[]> exportDetailSaleForm(
            @ApiParam(value = "销售单ID列表",required = true,example = "1,2,3") List<String> ids) {
        return null;
    }

    @Override
    @PostMapping(value = "/import" , consumes = "multipart/form-data")
    @ApiOperation(value = "导入销售单简单报表")
    public JsonVO<String> exportDetailSaleForm(
            @ApiParam(value = "导入文件excel",required = true) MultipartFile file) {
        return null;
    }


    /**
     * 修改销售单
     * */
    @PutMapping("/updateSale")
    @ApiOperation(value = "修改销售单")
    @Override
    public JsonVO<SaleDTO> updateSale(
            @ApiParam(value = "销售单数据 必须包含id")
            @RequestBody SaleDTO saleDTO) {
        return null;
    }

    /**
     * 删除销售单(支持批量)
     * */

    @DeleteMapping("/deleteSales")
    @ApiOperation(value = "删除销售单(支持批量)")
    @Override
    public JsonVO<Integer> batchDeleteSales(
            @ApiParam(value = "要删除的销售单id列表",required = true,example = "[1,2,3]")
            @RequestBody List<Integer> ids) {
        return null;
    }

    /**
     * 核对/反核对(支持批量)
     * */
    @PostMapping("/check")
    @ApiOperation(value = "核对/反核对(支持批量)")
    @Override
    public JsonVO<Integer> checkSales(
            @RequestBody List<Integer> ids,
            @RequestParam boolean check) {
        return null;
    }

    /**
     * 审核/反审核(支持批量)
     * */
    @PostMapping("/examine")
    @ApiOperation(value = "审核/反审核(支持批量)")
    @Override
    public JsonVO<Integer> examineSales(
            @RequestBody List<Integer> ids,
            @RequestParam boolean examine) {
        return null;
    }

    @GetMapping("/getSaleDetail")
    @ApiOperation(value = "获取销售单详情")
    @Override
    public JsonVO<List<SaleDetailDTO>> getSaleDetail(
            @ApiParam(value = "客户") @RequestParam(required = false) String customer,
            @ApiParam(value = "单据时间") @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime time,
            @ApiParam(value = "单据编号") @RequestParam(required = false) String number) {
        return saleFormService.getSaleDetail(customer, time, number);
    }

    @GetMapping("/getGenerateReturnData")
    @ApiOperation(value = "获取生成销售退货单数据")
    @Override
    public JsonVO<SaleReturnGenerateDTO> getGenerateReturnData(
            @ApiParam(value = "销售单ID", required = true) @RequestParam String saleId) {
        return saleFormService.getGenerateReturnData(saleId);
    }
}