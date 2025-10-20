package com.zeroone.star.sale.controller;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j4.sale.SaleOrderListDTO;
import com.zeroone.star.project.j4.SaleOrderApis;
import com.zeroone.star.project.query.j4.sale.SaleOrderQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.util.List;

/**
 * <p>
 * 描述：销售管理-销售订单控制器类
 * </p>
 * <p>版权：&copy;01星球</p>
 * <p>地址：01星球总部</p>
 * @author 阿伟学长
 * @version 1.0.0
 */
@RestController
@RequestMapping("/sale/order")
@Api(tags = "销售订单")
@Validated
public class SaleOrderController implements SaleOrderApis {

    /**
     * 获取销售订单列表（条件+分页）
     */
    @GetMapping("/saleOrdersList")
    @ApiOperation(value = "获取销售订单列表（条件+分页）")
    @Override
    public JsonVO<PageDTO<SaleOrderListDTO>> saleOrdersList(
            @ApiParam(value = "查询参数") SaleOrderQuery query) {
        return null;
    }

    /**
     * 获取销售订单详情
     */
    @GetMapping("/saleOrderDetail")
    @ApiOperation(value = "获取销售订单详情")
    @Override
    public JsonVO<SaleOrderListDTO> saleOrderDetail(
            @ApiParam(value = "销售订单ID") String id) {
        return null;
    }
    @GetMapping(value = "/export-simple",produces = "application/octet-stream")
    @ApiOperation(value = "导出销售订单简单报表")
    @Override
    public ResponseEntity<byte[]> exportSimpleSaleOrders(
            @ApiParam(value = "销售订单ID列表",required = true,example = "1,2,3") List<String> ids) {
        return null;
    }

    @GetMapping(value = "/export-detail", produces = "application/octet-stream")
    @ApiOperation(value = "导出销售订单详情报表")
    @Override
    public ResponseEntity<byte[]> exportDetailSaleOrders(
            @ApiParam(value = "销售订单ID列表",required = true,example = "1,2,3") List<String> ids) {
        return null;
    }

    @Override
    @PostMapping(value = "/import" , consumes = "multipart/form-data")
    @ApiOperation(value = "导入销售订单简单报表")
    public JsonVO<String> exportDetailSaleOrders(
            @ApiParam(value = "导入文件excel",required = true) MultipartFile file) {
        return null;
    }


}
