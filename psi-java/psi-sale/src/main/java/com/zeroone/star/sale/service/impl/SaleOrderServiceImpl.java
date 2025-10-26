package com.zeroone.star.sale.service.impl;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j4.sale.PurchaseOrderGenerateDTO;
import com.zeroone.star.project.dto.j4.sale.SaleOrderGenerateDTO;
import com.zeroone.star.project.dto.j4.sale.SaleOrderListDTO;
import com.zeroone.star.project.query.j4.sale.SaleOrderQuery;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.sale.mapper.SaleOrderMapper;
import com.zeroone.star.sale.service.SaleOrderService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class SaleOrderServiceImpl implements SaleOrderService {

    @Resource
    private SaleOrderMapper saleOrderMapper;

    @Override
    public JsonVO<PageDTO<SaleOrderListDTO>> page(SaleOrderQuery query) {
        // 防止非法分页参数
        long pageIndex = query.getPageIndex() < 1 ? 1 : query.getPageIndex();
        long pageSize = query.getPageSize() < 1 ? 10 : query.getPageSize(); // 默认10条
        Page<SaleOrderListDTO> mpPage = new Page<>(pageIndex, pageSize);

        Page<SaleOrderListDTO> resultPage = saleOrderMapper.list(mpPage, query);

        PageDTO<SaleOrderListDTO> pageDTO = PageDTO.create(resultPage);

        return JsonVO.success(pageDTO);
    }

    /**
     * 生成销售单数据
     */
    public JsonVO<SaleOrderGenerateDTO> generateSaleOrderData(String saleId){
        // 1. 调用 Mapper 查询数据
       SaleOrderGenerateDTO saleOrderGenerateDTO = saleOrderMapper.selectSaleById(saleId);

        // 2. 封装响应结果
        if (saleOrderGenerateDTO == null) {
            return JsonVO.create(null, 10008, "未找到该销售单");
        }
        return JsonVO.success(saleOrderGenerateDTO);
    }

    /**
     *生成采购单
     */
    @Override
    public JsonVO<PurchaseOrderGenerateDTO> generatePurchaseOrderData(String purchaseId) {
        // 1. 调用 Mapper 查询数据
        PurchaseOrderGenerateDTO purchaseOrderGenerateDTO = saleOrderMapper.selectPurchaseById(purchaseId);

        // 2. 封装响应结果
        if (purchaseOrderGenerateDTO == null) {
            return JsonVO.create(null, 10008, "未找到该采购单");
        }
        return JsonVO.success(purchaseOrderGenerateDTO);
    }


}