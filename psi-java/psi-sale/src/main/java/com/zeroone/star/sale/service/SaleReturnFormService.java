package com.zeroone.star.sale.service;

import com.zeroone.star.project.dto.j4.sale.SalesReturnOrderDTO;
import com.zeroone.star.project.vo.JsonVO;

public interface SaleReturnFormService {

    /**
     * 新增销售退货单
     */
    boolean addSalesReturnOrder(SalesReturnOrderDTO dto);

    /**
     * 修改销售退货单
     */
    boolean updateSalesReturnOrder(SalesReturnOrderDTO dto);

    /**
     * 删除销售退货单
     */
    boolean deleteSalesReturnOrder(String id);
}
