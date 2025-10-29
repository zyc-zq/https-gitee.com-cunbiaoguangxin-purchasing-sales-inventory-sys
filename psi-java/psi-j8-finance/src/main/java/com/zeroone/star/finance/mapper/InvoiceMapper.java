package com.zeroone.star.finance.mapper;

import com.zeroone.star.finance.entity.Invoice;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import com.zeroone.star.finance.entity.InvoiceExportDTO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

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
     * @return List<InvoiceExportDTO>
     */
    List<InvoiceExportDTO> getInvoiceExportData();
}
