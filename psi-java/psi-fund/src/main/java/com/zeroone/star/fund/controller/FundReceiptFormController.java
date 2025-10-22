package com.zeroone.star.fund.controller;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j4.fund.FundReceiptDetailDTO;
import com.zeroone.star.project.dto.j4.fund.FundReceiptListDTO;
import com.zeroone.star.project.j4.FundReceiptFormApis;
import com.zeroone.star.project.query.j4.fund.FundReceiptListQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * <p>
 * 描述：资金管理-收款单控制器类
 * </p>
 * <p>版权：&copy;01星球</p>
 * <p>地址：01星球总部</p>
 * @author 阿伟学长
 * @version 1.0.0
 */
@RestController
@RequestMapping("/fund/receipt")
@Api(tags = "收款单")
public class FundReceiptFormController implements FundReceiptFormApis {
    /**
     * 获取收款单列表（条件+分页）
     */
    @GetMapping("/fundReceiptList")
    @ApiOperation(value = "获取销售订单列表（条件+分页）")
    @Override
    public JsonVO<PageDTO<FundReceiptListDTO>> fundReceiptList(
            @ApiParam(value = "查询参数") FundReceiptListQuery query) {
        return null;
    }

    /**
     * 获取收款单详情
     */
    @GetMapping("/fundReceiptDetail")
    @ApiOperation(value = "获取销售订单详情")
    @Override
    public JsonVO<FundReceiptDetailDTO> fundReceiptDetail(
            @ApiParam(value = "收款单ID") String id) {
        return null;
    }
}
