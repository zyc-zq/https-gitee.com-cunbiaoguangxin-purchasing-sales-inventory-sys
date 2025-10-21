package com.zeroone.star.sale.controller;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j4.sale.SaleOrderExportDetailDTO;
import com.zeroone.star.project.dto.j4.sale.SaleOrderExportSimpleDTO;
import com.zeroone.star.project.dto.j4.sale.SaleOrderImportDTO;
import com.zeroone.star.project.dto.j4.sale.SaleOrderListDTO;
import com.zeroone.star.project.j4.SaleApis;
import com.zeroone.star.project.query.j4.sale.SaleOrderQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * <p>
 * 描述：销售管理控制器类
 * </p>
 * <p>版权：&copy;01星球</p>
 * <p>地址：01星球总部</p>
 * @author 阿伟学长
 * @version 1.0.0
 */
@RestController
@RequestMapping("/sale")
@Api(tags = "销售管理")
@Validated
public class SaleController implements SaleApis {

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

    /**
     * 上传销售订单CSV文件并导入数据
     * @param file 销售订单CSV文件
     * @return 导入结果DTO
     */
    @PostMapping("/saleOrderImport")
    @ApiOperation(value="上传销售订单CSV文件并导入数据")
    @Override
    public JsonVO<SaleOrderImportDTO> saleOrderImport(
            @ApiParam(value = "销售订单CSV文件", required = true)
            @RequestPart("file") MultipartFile file) {
        return null;
    }


    /**
     * 导出销售订单简单报表
     * @param saleOrderExportSimpleList 导出数据列表
     * @return 报表字节流响应
     */
    @PostMapping("/saleOrderExportSimple")
    @ApiOperation(value="导出简单报表")
    @Override
    public ResponseEntity<byte[]> saleOrderExportSimple(
            @ApiParam(value = "详细报表导出数据列表（必填）", required = true)
            @RequestBody List<SaleOrderExportSimpleDTO> saleOrderExportSimpleList) {
        return null;
    }

    /**
     * 导出销售订单详细报表
     * @param saleOrderExportDetailList 导出数据列表
     * @return 报表字节流响应
     */
    @PostMapping("saleOrderExportDetail")
    @ApiOperation(value="导出详细报表")
    @Override
    public ResponseEntity<byte[]> saleOrderExportDetail(
            @ApiParam(value="上传报表",required = true)
            @RequestBody List<SaleOrderExportDetailDTO> saleOrderExportDetailList) {
        return null;
    }



}
