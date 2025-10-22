package com.zeroone.star.sale.controller;

import com.zeroone.star.project.dto.j4.sale.SalesReturnOrderDTO;
import com.zeroone.star.project.j4.SaleReturnFormApis;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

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
@RequestMapping("/sale/return")
@Api(tags = "销售退货单")
@Validated
public class SaleReturnFormController implements SaleReturnFormApis {

    @Override
    @PostMapping("/addSalesReturnOrder")
    @ApiOperation(value = "新增退货销售单")
    public JsonVO<String> addSalesReturnOrder(@RequestBody SalesReturnOrderDTO dto) {
        return null;
    }

    @Override
    @PutMapping("/updateSalesReturnOrder")
    @ApiOperation(value = "修改退货销售单")
    public JsonVO<String> updateSalesReturnOrder(@RequestBody SalesReturnOrderDTO dto) {
        return null;
    }

    @Override
    @DeleteMapping("/deleteSalesReturnOrder")
    @ApiOperation(value = "删除退货销售单")
    public JsonVO<String> deleteSalesReturnOrder(@RequestBody String id) {
        return null;
    }
}
