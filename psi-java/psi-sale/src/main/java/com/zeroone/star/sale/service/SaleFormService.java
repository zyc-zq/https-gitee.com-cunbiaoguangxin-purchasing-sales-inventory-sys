package com.zeroone.star.sale.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.zeroone.star.project.dto.j4.sale.SaleDTO;
import com.zeroone.star.sale.controller.entity.SaleDO;

import java.util.List;

public interface SaleFormService extends IService<SaleDO> {
    void addSale(SaleDTO saleDTO);

    void updateSale(SaleDTO saleDTO);

    int batchDeleteSales(List<String> ids);

    Integer checkSales(List<String> ids, boolean check);

    Integer examineSales(List<String> ids, boolean examine);
}
