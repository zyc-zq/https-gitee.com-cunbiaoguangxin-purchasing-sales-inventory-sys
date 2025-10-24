package com.zeroone.star.sale.controller;

import com.zeroone.star.project.dto.j4.sale.SaleReturnIdsDTO;
import com.zeroone.star.project.j4.SaleReturnFormApis;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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

    @PostMapping("/return/check")
    @ApiOperation(value = "核对退货单(支持批量)")
    public JsonVO<Integer> salereturncheck(@RequestBody @ApiParam(value = "退货单ID对象",required = true) SaleReturnIdsDTO saleReturnIdsDTO) {
        System.out.println(saleReturnIdsDTO.getIds());
        System.out.println(saleReturnIdsDTO.getStatus());
        return null;
    }
    @PostMapping("/return/examine")
    @ApiOperation(value = "审核退货单(支持批量)")
    public JsonVO<Integer> examine(@RequestBody @ApiParam(value = "退货单ID对象",required = true)SaleReturnIdsDTO saleReturnIdsDTO) {
        System.out.println(saleReturnIdsDTO.getIds());
        System.out.println(saleReturnIdsDTO.getStatus());
        return null;
    }
}
