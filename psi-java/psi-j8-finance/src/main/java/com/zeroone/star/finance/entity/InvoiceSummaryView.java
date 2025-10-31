package com.zeroone.star.finance.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * VIEW
 * </p>
 *
 * @author fy
 * @since 2025-10-30
 */
@Getter
@Setter
@TableName("invoice_summary_view")
public class InvoiceSummaryView implements Serializable {

    private static final long serialVersionUID = 1L;

    private String 单据类型;

    private String 所属组织;

    private String 往来单位;

    private LocalDateTime 单据时间;

    private String 单据编号;

    private String 发票状态;

    private BigDecimal 单据金额;

    private BigDecimal 已开票金额;

    private BigDecimal 未开票金额;


}
