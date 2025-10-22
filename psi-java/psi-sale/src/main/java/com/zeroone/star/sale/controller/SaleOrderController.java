package com.zeroone.star.sale.controller;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j4.sale.SaleOrderListDTO;
import com.zeroone.star.project.j4.SaleOrderApis;
import com.zeroone.star.project.query.j4.sale.SaleOrderQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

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

    /**
     * 批量删除销售订单
     */
    @DeleteMapping("/saleOrdersDelete")
    @ApiOperation(value = "批量删除销售订单")
    @Override
    public JsonVO<SaleOrderListDTO> saleOrderDelete(
            @ApiParam(value = "订单ID列表") @RequestParam List<String> ids) {
        return null;
    }

    /**
     * 新增销售订单
     */
    @PostMapping("/saleOrdersAdd")
    @ApiOperation(value = "新增销售订单")
    @Override
    public JsonVO<SaleOrderListDTO> saleOrderAdd(
            @ApiParam(value = "销售订单实体") @RequestBody SaleOrderListDTO dto) {
        return null;
    }

    /**
     * 修改销售订单
     */
    @PutMapping("/saleOrdersUpdate")
    @ApiOperation(value = "修改销售订单")
    @Override
    public JsonVO<SaleOrderListDTO> saleOrderChange(
            @ApiParam(value = "销售订单实体") @RequestBody SaleOrderListDTO dto) {
        return null;
    }

    /**
     * 批量审核/反审核销售订单
     */
    @PostMapping("/saleOrdersVerify")
    @ApiOperation(value = "批量审核/反审核销售订单")
    @Override
    public JsonVO<SaleOrderListDTO> verifyOrder(
            @ApiParam(value = "订单ID列表") @RequestBody List<String> ids,
            @ApiParam(value = "状态数字（1表示审核，0表示反审核）") @RequestParam Integer num) {
        return null;
    }
}
