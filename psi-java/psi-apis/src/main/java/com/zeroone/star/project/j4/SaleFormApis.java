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

import java.time.LocalDateTime;
import java.util.List;

public interface SaleFormApis {


    @ApiOperation(value = "获取销售单列表（条件+分页）")
    JsonVO<PageDTO<SaleListDTO>> getSaleList(
            @ApiParam(value = "查询参数") SaleQuery query);


    @ApiOperation(value = "获取销售单详情")
    JsonVO<List<SaleDetailDTO>> getSaleDetail(
            @ApiParam(value = "客户") String customer,
            @ApiParam(value = "单据时间") LocalDateTime time,
            @ApiParam(value = "单据编号") String number);


    @ApiOperation(value = "获取生成销售退货单数据")
    JsonVO<SaleReturnGenerateDTO> getGenerateReturnData(
            @ApiParam(value = "销售单ID", required = true) String saleId);
}