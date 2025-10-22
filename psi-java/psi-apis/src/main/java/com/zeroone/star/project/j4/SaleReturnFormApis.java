package com.zeroone.star.project.j4;

import com.zeroone.star.project.dto.j4.sale.SaleReturnDTO;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * <p>
 * 描述：销售管理-销售退货单接口
 * </p>
 * <p>版权：&copy;01星球</p>
 * <p>地址：01星球总部</p>
 * @author 阿伟学长
 * @version 1.0.0
 */
public interface SaleReturnFormApis {
    @PostMapping("/addSaleReturn")
    @ApiOperation(value = "生成销售退货单数据")
    JsonVO<SaleReturnDTO> addSaleReturn(
            @ApiParam(value = "销售单ID", required = true) String saleId);
}
