package com.zeroone.star.sale.controller;

import com.zeroone.star.project.dto.j4.sale.SaleReturnDTO;
import com.zeroone.star.project.j4.SaleReturnFormApis;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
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
