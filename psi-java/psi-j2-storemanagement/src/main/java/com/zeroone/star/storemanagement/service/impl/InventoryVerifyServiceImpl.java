package com.zeroone.star.storemanagement.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zeroone.star.project.components.easyexcel.EasyExcelComponent;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j2.store.*;
import com.zeroone.star.project.query.j2.store.InventoryQuery;
import com.zeroone.star.storemanagement.entity.GoodsDO;
import com.zeroone.star.storemanagement.mapper.AttrMapper;
import com.zeroone.star.storemanagement.mapper.GoodsMapper;
import com.zeroone.star.storemanagement.mapper.InventoryMapper;
import com.zeroone.star.storemanagement.mapper.InventoryVerifyMapper;
import com.zeroone.star.storemanagement.service.InventoryVerifyService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
public class InventoryVerifyServiceImpl implements InventoryVerifyService {

    @Autowired
    InventoryVerifyMapper inventoryVerifyMapper;

    @Autowired
    GoodsMapper goodsMapper;

    @Autowired
    AttrMapper attrMapper;

    @Autowired
    EasyExcelComponent easyExcelComponent;

    /**
     * 获取盘盈单数据
     * @param inventoryVerifyList
     * @return
     */
    @Override
    public PageDTO<OtherInListInfoDTO> getInventoryPlus(InventoryVerifyListDTO inventoryVerifyList) {

        GoodsDO good = goodsMapper.selectById(inventoryVerifyList.getId());

        List<OtherInListInfoDTO> list= new ArrayList<>();

        List<WarehouseStockDTO> warehouses = inventoryVerifyList.getWarehouses();
        for (WarehouseStockDTO warehouse : warehouses) {
            String attrName = attrMapper.selectById(warehouse.getAttrId()).getName();

            OtherInListInfoDTO otherInListInfoDTO = OtherInListInfoDTO.builder()
                    .goods(String.valueOf(inventoryVerifyList.getId()))
                    .attr(attrName)
                    .unit(good.getUnit())
                    .warehouse(String.valueOf(Integer.parseInt(warehouse.getWarehouseId())))
                    .price(good.getBuy())
                    .nums(inventoryVerifyList.getInventoryDifference())
                    .total(inventoryVerifyList.getInventoryDifference().multiply(good.getBuy()))
                    .build();
            list.add(otherInListInfoDTO);
        }


        //TODO page分页，尚未实现
        PageDTO<OtherInListInfoDTO> page = new PageDTO<>();
        page.setRows(list);

        return page;
    }

    /**
     * 获取盘亏单数据
     * @param inventoryVerifyList
     * @return
     */
    @Override
    public PageDTO<OtherOutListInfoDTO> getInventoryReduce(InventoryVerifyListDTO inventoryVerifyList) {
        GoodsDO good = goodsMapper.selectById(inventoryVerifyList.getId());


        List<OtherOutListInfoDTO> list= new ArrayList<>();

        List<WarehouseStockDTO> warehouses = inventoryVerifyList.getWarehouses();
        for (WarehouseStockDTO warehouse : warehouses) {
            String attrName = attrMapper.selectById(warehouse.getAttrId()).getName();

            OtherOutListInfoDTO otherOutListInfoDTO = OtherOutListInfoDTO.builder()
                    .goods(String.valueOf(inventoryVerifyList.getId()))
                    .attr(attrName)
                    .unit(good.getUnit())
                    .warehouse(warehouse.getWarehouseId())
                    .price(good.getBuy())
                    .nums(inventoryVerifyList.getInventoryDifference())
                    .total(inventoryVerifyList.getInventoryDifference().multiply(good.getBuy()))
                    .build();
            list.add(otherOutListInfoDTO);
        }


        //TODO page分页，尚未实现
        PageDTO<OtherOutListInfoDTO> page = new PageDTO<>();
        page.setRows(list);

        return page;
    }

    /**
     * 导出库存盘点单（不需要参数，直接在数据库去查）
     *
     * @param
     * @return
     */
    @Override
    public ByteArrayOutputStream exportInventoryVerifyExcel() throws IOException {
        try {
            // 查询数据
            List<InventoryVerifyListDTO> inventoryVerifyList = inventoryVerifyMapper.selectInventoryVerifyListDTO();
            log.info("库存盘点单导出数据：{}", inventoryVerifyList);

            if (inventoryVerifyList == null || inventoryVerifyList.isEmpty()) {
                log.warn("库存盘点单数据为空，将导出空Excel");
                inventoryVerifyList = new ArrayList<>();
            }

            // 使用EasyExcel组件导出数据
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            easyExcelComponent.export("库存盘点单", outputStream, InventoryVerifyListDTO.class,inventoryVerifyList);


            log.info("成功导出批次详情Excel，共{}条记录", inventoryVerifyList.size());

            outputStream.close();

            return outputStream;

        } catch (Exception e) {
            log.error("导出库存盘点单Excel失败", e);
            throw new IOException("导出库存盘点单Excel失败: " + e.getMessage(), e);
        }
    }

}
