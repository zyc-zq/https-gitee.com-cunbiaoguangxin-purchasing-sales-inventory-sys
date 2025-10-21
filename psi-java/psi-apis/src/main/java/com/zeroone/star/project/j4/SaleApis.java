package com.zeroone.star.project.j4;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j4.sale.SaleDetailDTO;
import com.zeroone.star.project.dto.j4.sale.SaleListDTO;
import com.zeroone.star.project.dto.j4.sale.SaleOrderListDTO;
import com.zeroone.star.project.dto.j4.sale.SaleReturnDTO;
import com.zeroone.star.project.query.j4.sale.SaleOrderQuery;
import com.zeroone.star.project.query.j4.sale.SaleQuery;
import com.zeroone.star.project.vo.JsonVO;

/**
 * <p>
 * 描述：销售管理接口
 * </p>
 * <p>版权：&copy;01星球</p>
 * <p>地址：01星球总部</p>
 * @author 阿伟学长
 * @version 1.0.0
 */
public interface SaleApis {

    /**
     * 获取销售订单列表（条件+分页）
     */
    JsonVO<PageDTO<SaleOrderListDTO>> saleOrdersList(SaleOrderQuery query);

    /**
     * 获取指定销售订单详情
     */
    JsonVO<SaleOrderListDTO> saleOrderDetail(String id);
    /**
     * 获取销售单列表（条件+分页）
     */
    JsonVO<PageDTO<SaleListDTO>> getSaleList(SaleQuery query);

    /**
     * 获取销售单详情
     */
    JsonVO<SaleDetailDTO> getSaleDetail(String id);

    /**
     * 生成销售退货单数据
     */
    JsonVO<SaleReturnDTO> addSaleReturn(String saleId);
}
