package com.zeroone.star.project.j4;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j4.sale.SaleDetailDTO;
import com.zeroone.star.project.dto.j4.sale.SaleListDTO;
import com.zeroone.star.project.dto.j4.sale.SaleReturnGenerateDTO;
import com.zeroone.star.project.query.j4.sale.SaleQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * <p>
 * 描述：销售管理-销售单接口
 * </p>
 * <p>版权：&copy;01星球</p>
 * <p>地址：01星球总部</p>
 * @author 阿伟学长
 * @version 1.0.0
 */
public interface SaleFormApis {

    @GetMapping("/getSaleList")
    @ApiOperation(value = "获取销售单列表（条件+分页）")
    JsonVO<PageDTO<SaleListDTO>> getSaleList(
            @ApiParam(value = "查询参数") SaleQuery query);

    @GetMapping("/getSaleDetail")
    @ApiOperation(value = "获取销售单详情")
    JsonVO<SaleDetailDTO> getSaleDetail(
            @ApiParam(value = "销售单ID", required = true) String id);

    @GetMapping("/getGenerateReturnData")
    @ApiOperation(value = "获取生成销售退货单数据")
    JsonVO<SaleReturnGenerateDTO> getGenerateReturnData(
            @ApiParam(value = "销售单ID", required = true) String saleId);
}
