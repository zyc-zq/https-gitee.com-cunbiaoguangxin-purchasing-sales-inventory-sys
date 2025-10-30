package com.zeroone.star.sale.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zeroone.star.project.dto.j4.sale.PurchaseOrderGenerateDTO;
import com.zeroone.star.project.dto.j4.sale.SaleOrderGenerateDTO;
import com.zeroone.star.project.dto.j4.sale.SaleOrderListDTO;
import com.zeroone.star.project.query.j4.sale.SaleOrderQuery;
import com.zeroone.star.sale.entity.SaleOrder;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface SaleOrderMapper extends BaseMapper<SaleOrder> {

    /**
     * 查询销售订单分页数据
     * @param page 分页参数（必须传入，MP 才会分页）
     * @param query 查询条件
     * @return 分页结果（IPage）
     */
    Page<SaleOrderListDTO> list(Page<SaleOrderListDTO> page, @Param("query") SaleOrderQuery query);

    /**
     * 根据查询条件查询销售订单
     * @param saleOrder 查询条件
     * @return 销售订单列表
     */
    List<SaleOrder> getByQuery(SaleOrder saleOrder);

    /**
     * 根据 ID 查询销售单
     * @param saleId 销售单主键 ID
     * @return 销售单数据
     */
    SaleOrderGenerateDTO selectSaleById(String saleId);

    PurchaseOrderGenerateDTO selectPurchaseById(String purchaseId);
}