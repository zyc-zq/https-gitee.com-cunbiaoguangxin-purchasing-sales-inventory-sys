package com.zeroone.star.project.j4;

import com.zeroone.star.project.dto.j4.sale.SaleDTO;
import com.zeroone.star.project.vo.JsonVO;

import java.util.List;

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
    /**
     * 新增销售单
     * */
    JsonVO<SaleDTO> addSale(SaleDTO saleDTO);

    /**
     * 修改销售单
     * */
    JsonVO<SaleDTO> updateSale(SaleDTO saleDTO);

    /**
     * 删除销售单(支持批量)
     * */
    JsonVO<Integer> batchDeleteSales(List<Integer> ids);

    /**
     * 核对/反核对(支持批量)
     * */
    JsonVO<Integer> checkSales(List<Integer> ids, boolean check);

    /**
     * 审核/反审核(支持批量)
     * */
    JsonVO<Integer> examineSales(List<Integer> ids, boolean examine);
}
