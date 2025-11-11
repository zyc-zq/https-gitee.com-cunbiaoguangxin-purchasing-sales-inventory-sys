package com.zeroone.star.finance.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zeroone.star.finance.entity.BillSnapshot;
import com.zeroone.star.finance.entity.Invoice;
import com.zeroone.star.finance.entity.InvoiceExportDTO;
import com.zeroone.star.project.dto.j8.finance.tradeinvoice.TradeInvoiceDTO;
import com.zeroone.star.project.query.j8.finance.tradeinvoice.TradeInvoiceKey;
import com.zeroone.star.project.query.j8.finance.tradeinvoice.TradeInvoiceQuery;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 发票详情 Mapper 接口
 * </p>
 *
 * @author 幻風
 * @since 2025-10-24
 */
@Mapper
public interface InvoiceMapper extends BaseMapper<Invoice> {

    /**
     * 查询购销发票的数据
     *
     * @return List<InvoiceExportDTO>
     */
    List<InvoiceExportDTO> getInvoiceExportData(List<String> ids);

    /**
     * 更新订单表的开发票状态
     *
     * @param type  单据类型
     * @param money 金额
     */
    void updateOrderWithInvoice(String clazz, String type, BigDecimal money);

    /**
     * 查询发票列表（支持条件查询+分页）
     *
     * @param query 查询参数
     * @return IPage<Invoice>
     */
    IPage<TradeInvoiceDTO> selectInvoiceWithConditions(Page<TradeInvoiceDTO> page, @Param("q") TradeInvoiceQuery query);


    List<BillSnapshot> selectBillSnapshot(@Param("buyIds") List<String> buyIds,
                                          @Param("breIds") List<String> breIds,
                                          @Param("sellIds") List<String> sellIds,
                                          @Param("sreIds") List<String> sreIds);

    List<TradeInvoiceDTO> selectInvoiceListByKeys(@Param("keys") List<TradeInvoiceKey> keys);
}
