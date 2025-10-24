package com.zeroone.star.project.dto.j6.payment_order;

import com.zeroone.star.project.vo.j6.payment_order.PaymentOrderExportVO;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class PaymentOrderPdfDTO {
    private BigDecimal totalAmount; // 总金额
    private List<PaymentOrderExportVO> orderList; // 明细列表
}