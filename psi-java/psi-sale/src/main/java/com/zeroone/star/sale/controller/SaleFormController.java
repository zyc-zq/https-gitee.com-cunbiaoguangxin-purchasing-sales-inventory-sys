package com.zeroone.star.sale.controller;

import com.zeroone.star.project.dto.j4.sale.SaleDTO;
import com.zeroone.star.project.j4.SaleFormApis;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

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

}
