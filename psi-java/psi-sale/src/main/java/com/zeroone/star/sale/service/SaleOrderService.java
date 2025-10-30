package com.zeroone.star.sale.service;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j4.sale.PurchaseOrderGenerateDTO;
import com.zeroone.star.project.dto.j4.sale.SaleOrderGenerateDTO;
import com.zeroone.star.project.dto.j4.sale.SaleOrderListDTO;
import com.zeroone.star.project.dto.j4.sale.SaleOrderVerifyDTO;
import com.zeroone.star.project.query.j4.sale.SaleOrderQuery;
import com.zeroone.star.project.vo.JsonVO;
import org.springframework.web.bind.annotation.RequestBody;

import javax.validation.Valid;

import java.util.List;

public interface SaleOrderService {
    /**
     * 分页查询销售订单
     */
    JsonVO<PageDTO<SaleOrderListDTO>> page(SaleOrderQuery query);

    /**
     * 查询销售单
     * @param saleId 销售单id
     * @return 返回销售单数据
     */
    JsonVO<SaleOrderGenerateDTO> generateSaleOrderData(String saleId);

    /**
     * 查询采购单
     * @param purchaseId 采购单id
     * @return 返回采购单数据
     */
    JsonVO<PurchaseOrderGenerateDTO> generatePurchaseOrderData(String purchaseId);

    Boolean saleOrderDelete(List<String> ids);

    Boolean saleOrderAdd(SaleOrderListDTO dto);

    Boolean saleOrderChange(SaleOrderListDTO dto);

    Boolean verifyOrder(SaleOrderVerifyDTO request);

}