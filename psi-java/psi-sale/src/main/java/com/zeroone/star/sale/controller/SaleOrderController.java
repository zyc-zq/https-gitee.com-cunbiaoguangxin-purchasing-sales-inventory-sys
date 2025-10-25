package com.zeroone.star.sale.controller;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j4.sale.SaleOrderInfoDTO;
import com.zeroone.star.project.dto.j4.sale.SaleOrderListDTO;
import com.zeroone.star.project.j4.SaleOrderApis;
import com.zeroone.star.project.query.j4.sale.SaleOrderQuery;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.sale.service.SaleOrderInfoService;
import com.zeroone.star.sale.service.SaleOrderService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.time.LocalDateTime;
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
    @Resource
    private SaleOrderService saleOrderService;

    @Resource
    private SaleOrderInfoService saleOrderInfoService;

    /**
     * 获取销售订单列表（条件+分页）
     */
    @PostMapping("/saleOrdersList")
    @ApiOperation(value = "获取销售订单列表（条件+分页）")
    @Override
    public JsonVO<PageDTO<SaleOrderListDTO>> saleOrdersList(
            @ApiParam(value = "查询参数") @RequestBody SaleOrderQuery query) {
        return saleOrderService.page(query);
    }

    /**
     * 获取指定销售订单详情
     */
    @GetMapping("/saleOrderInfo")
    @ApiOperation(value = "获取指定销售订单详情")
    @Override
    public JsonVO<List<List<SaleOrderInfoDTO>>> saleOrderDetail(
            @ApiParam(value = "客户")String customer,
            @ApiParam(value = "单据日期")LocalDateTime time,
            @ApiParam(value = "单据编号")String number) {
        return saleOrderInfoService.getByQuery(customer, time, number);
    }


}
