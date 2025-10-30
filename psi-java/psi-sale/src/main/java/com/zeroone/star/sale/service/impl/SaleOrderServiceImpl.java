package com.zeroone.star.sale.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j4.sale.PurchaseOrderGenerateDTO;
import com.zeroone.star.project.dto.j4.sale.SaleOrderGenerateDTO;
import com.zeroone.star.project.dto.j4.sale.SaleOrderListDTO;
import com.zeroone.star.project.dto.j4.sale.SaleOrderVerifyDTO;
import com.zeroone.star.project.query.j4.sale.SaleOrderQuery;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.sale.entity.SaleOrder;
import com.zeroone.star.sale.mapper.SaleOrderMapper;
import com.zeroone.star.sale.service.SaleOrderService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class SaleOrderServiceImpl extends ServiceImpl<SaleOrderMapper, SaleOrder> implements SaleOrderService {

    @Resource
    private SaleOrderMapper saleOrderMapper;

    @Override
    public JsonVO<PageDTO<SaleOrderListDTO>> page(SaleOrderQuery query) {
        long pageIndex = query.getPageIndex() < 1 ? 1 : query.getPageIndex();
        long pageSize = query.getPageSize() < 1 ? 10 : query.getPageSize();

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



    @Override
    public Boolean saleOrderDelete(List<String> ids) {
        return remove(new QueryWrapper<SaleOrder>().in("id", ids));
    }

    @Override
    public Boolean saleOrderAdd(SaleOrderListDTO dto) {
        SaleOrder entity = new SaleOrder();
        BeanUtils.copyProperties(dto, entity);
        return save(entity);
    }

    @Override
    public Boolean saleOrderChange(SaleOrderListDTO dto) {
        SaleOrder entity = new SaleOrder();
        BeanUtils.copyProperties(dto, entity);
        return updateById(entity);
    }

    @Override
    public Boolean verifyOrder(SaleOrderVerifyDTO request) {
        UpdateWrapper<SaleOrder> wrapper = new UpdateWrapper<>();
        wrapper.in("id", request.getIds());
        wrapper.set("examine", request.getNum());
        return update(wrapper);
    }
}
