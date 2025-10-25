package com.zeroone.star.sale.service;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j4.sale.SaleOrderListDTO;
import com.zeroone.star.project.query.j4.sale.SaleOrderQuery;
import com.zeroone.star.project.vo.JsonVO;

public interface SaleOrderService {
    /**
     * 分页查询销售订单
     */
    JsonVO<PageDTO<SaleOrderListDTO>> page(SaleOrderQuery query);
}