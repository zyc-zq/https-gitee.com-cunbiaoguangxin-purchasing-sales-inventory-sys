package com.zeroone.star.project.j4;

import com.zeroone.star.project.dto.j4.sale.SaleReturnIdsDTO;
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
     * 核对/反核对销售退货单
     */
    JsonVO salereturncheck(SaleReturnIdsDTO saleReturnIdsDTO);
    /**
     * 审核/反审核销售退货单
     */
    JsonVO examine(SaleReturnIdsDTO saleReturnIdsDTO);
}
