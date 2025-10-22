package com.zeroone.star.project.j4;

import com.zeroone.star.project.dto.j4.sale.SalesReturnOrderDTO;
import com.zeroone.star.project.vo.JsonVO;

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
    /**
     * 新增销售退货单
     */
    JsonVO<String> addSalesReturnOrder(SalesReturnOrderDTO dto);

    /**
     * 修改销售退货单
     */
    JsonVO<String> updateSalesReturnOrder(SalesReturnOrderDTO dto);

    /**
     * 删除销售退货单
     */
    JsonVO<String> deleteSalesReturnOrder(String id);
}
