package com.zeroone.star.sale.controller;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j4.sale.SaleOrderListDTO;
import com.zeroone.star.project.j4.SaleApis;
import com.zeroone.star.project.query.j4.sale.SaleOrderQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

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
     * 删除销售订单
     * @param id 订单ID
     * @return 删除结果
     */
    @DeleteMapping("/saleOrdersDelete/{id}")
    @ApiOperation(value = "删除销售订单")
    @Override
    public JsonVO<SaleOrderListDTO> saleOrderDelete(@PathVariable String id) {
        return null;
    }

    /**
     * 新增销售订单
     * @param dto 销售订单实体
     * @return 新增结果
     */
    @PostMapping("/saleOrdersAdd")
    @ApiOperation(value = "新增销售订单")
    public JsonVO<SaleOrderListDTO> saleOrderAdd(@RequestBody SaleOrderListDTO dto) {
        return null;
    }

    /**
     * 修改销售订单
     * @param dto 销售订单实体
     * @return 修改结果
     */
    @PutMapping("/saleOrdersUpdate")
    @ApiOperation(value = "修改销售订单")
    public JsonVO<SaleOrderListDTO> saleOrderChange(@RequestBody SaleOrderListDTO dto) {
        return null;
    }

    /**
     * 审核/反审核销售订单
     * @param id 订单ID
     * @param num 状态数字（例如1表示审核，0表示反审核）
     * @return 审核结果
     */
    @PostMapping("/saleOrdersVerify")
    @ApiOperation(value = "审核/反审核销售订单")
    public JsonVO<SaleOrderListDTO> verifyOrder(@RequestParam String id,
                                                @RequestParam Integer num) {
        return null;
    }
}
