// psi-sale/src/main/java/com/zeroone/star/sale/controller/SaleController.java
package com.zeroone.star.sale.controller;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j4.sale.SaleDetailDTO;
import com.zeroone.star.project.dto.j4.sale.SaleListDTO;
import com.zeroone.star.project.dto.j4.sale.SaleOrderListDTO;
import com.zeroone.star.project.dto.j4.sale.SaleReturnDTO;
import com.zeroone.star.project.j4.SaleApis;
import com.zeroone.star.project.query.j4.sale.SaleOrderQuery;
import com.zeroone.star.project.query.j4.sale.SaleQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
     * 获取销售单列表（条件+分页）
     */
    @GetMapping("/getSaleList")
    @ApiOperation(value = "获取销售单列表（条件+分页）")
    @Override
    public JsonVO<PageDTO<SaleListDTO>> getSaleList(
            @ApiParam(value = "查询参数") SaleQuery query) {
        return null;
    }

    /**
     * 获取销售单详情
     */
    @GetMapping("/getSaleDetail")
    @ApiOperation(value = "获取销售单详情")
    @Override
    public JsonVO<SaleDetailDTO> getSaleDetail(
            @ApiParam(value = "销售单ID", required = true) String id) {

        return null;
    }

    /**
     * 生成销售退货单数据
     */
    @PostMapping("/addSaleReturn")
    @ApiOperation(value = "生成销售退货单数据")
    @Override
    public JsonVO<SaleReturnDTO> addSaleReturn(
            @ApiParam(value = "销售单ID", required = true) String saleId) {

        return null;
    }
}