package com.zeroone.star.sale.controller;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j4.sale.SaleDetailDTO;
import com.zeroone.star.project.dto.j4.sale.SaleListDTO;
import com.zeroone.star.project.dto.j4.sale.SaleReturnGenerateDTO;
import com.zeroone.star.project.j4.SaleFormApis;
import com.zeroone.star.project.query.j4.sale.SaleQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/sale/form")
@Api(tags = "销售单")
@Validated
public class SaleFormController implements SaleFormApis {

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
     * 获取生成销售退货单数据
     */
    @GetMapping("/getGenerateReturnData")
    @ApiOperation(value = "获取生成销售退货单数据")
    @Override
    public JsonVO<SaleReturnGenerateDTO> getGenerateReturnData(
            @ApiParam(value = "销售单ID", required = true) String saleId) {
        return null;
    }
}