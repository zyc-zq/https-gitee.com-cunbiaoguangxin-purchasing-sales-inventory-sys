package com.zeroone.star.sale.service;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j4.sale.SaleOrderListDTO;
import com.zeroone.star.project.dto.j4.sale.SaleOrderVerifyDTO;
import com.zeroone.star.project.query.j4.sale.SaleOrderQuery;
import com.zeroone.star.project.vo.JsonVO;

import java.util.List;

public interface SaleOrderService {
    /**
     * 分页查询销售订单
     */
    JsonVO<PageDTO<SaleOrderListDTO>> page(SaleOrderQuery query);

    Boolean saleOrderDelete(List<String> ids);

    Boolean saleOrderAdd(SaleOrderListDTO dto);

    Boolean saleOrderChange(SaleOrderListDTO dto);

    Boolean verifyOrder(SaleOrderVerifyDTO request);

}