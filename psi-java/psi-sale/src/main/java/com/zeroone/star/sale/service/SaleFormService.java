package com.zeroone.star.sale.service;

import com.zeroone.star.project.dto.j4.sale.SaleDTO;

import java.util.List;

public interface SaleFormService{
    void addSale(SaleDTO saleDTO);

    void updateSale(SaleDTO saleDTO);

    int batchDeleteSales(List<String> ids);

    Integer checkSales(List<String> ids, boolean check);

    Integer examineSales(List<String> ids, boolean examine);
}
