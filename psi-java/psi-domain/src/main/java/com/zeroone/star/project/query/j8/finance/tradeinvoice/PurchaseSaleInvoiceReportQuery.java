package com.zeroone.star.project.query.j8.finance.tradeinvoice;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PurchaseSaleInvoiceReportQuery extends PurchaseSaleInvoiceQuery{
    public List<Integer> ids;
}
