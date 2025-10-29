package com.zeroone.star.finance.mapper;

import com.zeroone.star.finance.entity.InvoiceOneResult;
import com.zeroone.star.finance.entity.Invoice;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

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
     *获取购销发票
     * @return  List<InvoiceOneResult>
     */
    public List<InvoiceOneResult> selectInvoiceOneResult();
}
