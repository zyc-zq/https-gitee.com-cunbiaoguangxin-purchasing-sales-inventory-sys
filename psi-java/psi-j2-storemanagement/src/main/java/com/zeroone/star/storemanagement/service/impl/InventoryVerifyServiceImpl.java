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

        //TODO 判断序列号是否存在，然后导入
        if(good.getSerial() == 1){

        }

        List<OtherInListInfoDTO> list= new ArrayList<>();

        List<WarehouseStockDTO> warehouses = inventoryVerifyList.getWarehouses();
        for (WarehouseStockDTO warehouse : warehouses) {
            String attrName = attrMapper.selectAttrNameById(warehouse.getAttrId());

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

        //TODO 判断序列号是否存在，然后导入
        if(good.getSerial() == 1){

        }

        List<OtherOutListInfoDTO> list= new ArrayList<>();

        List<WarehouseStockDTO> warehouses = inventoryVerifyList.getWarehouses();
        for (WarehouseStockDTO warehouse : warehouses) {
            String attrName = attrMapper.selectAttrNameById(warehouse.getAttrId());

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
    public ResponseEntity<byte[]> exportInventoryVerifyExcel() {
        //定义输出流
        ByteArrayOutputStream out = new ByteArrayOutputStream();

//        //查找InventoryVerifyListDTO列表
//        List<InventoryVerifyListDTO> inventoryVerifyList = new ArrayList<>();
//        Page<InventoryListDTO> page = new Page<>(1,100000);
//        InventoryQuery inventoryQuery = new InventoryQuery();
//        Page<InventoryListDTO> inventoryListDTOPage = inventoryMapper.selectInventoryBaseList(page, inventoryQuery);
//
//        //将InventoryListDTO列表转换为InventoryVerifyListDTO列表
//        List<InventoryListDTO> records = inventoryListDTOPage.getRecords();
//        for (InventoryListDTO record : records) {
//            InventoryVerifyListDTO inventoryVerifyListDTO = new InventoryVerifyListDTO();
//            inventoryVerifyListDTO.setGoodId(Integer.valueOf(record.getId()));
//            inventoryVerifyListDTO.setName(record.getName());
//            inventoryVerifyListDTO.setTotalStock(String.valueOf(record.getTotalStock()));
//            inventoryVerifyListDTO.setNumber(record.getNumber());
//            inventoryVerifyListDTO.setSpec(record.getSpec());
//            inventoryVerifyListDTO.setCategoryId(Integer.valueOf(record.getCategoryData().getId()));
//            inventoryVerifyListDTO.setCategoryData(record.getCategoryData());
//            inventoryVerifyListDTO.setBrand(record.getBrand());
//            inventoryVerifyListDTO.setUnit(record.getUnit());
//            inventoryVerifyListDTO.setCode(record.getCode());
//            inventoryVerifyListDTO.setData(record.getRemark());
//            inventoryVerifyList.add(inventoryVerifyListDTO);
//        }

        List<InventoryVerifyListDTO> inventoryVerifyList = inventoryVerifyMapper.selectInventoryVerifyListDTO();
        log.info("库存盘点单导出数据：{}", inventoryVerifyList);
        try {
            easyExcelComponent.export("库存盘点单", out, InventoryVerifyListDTO.class,inventoryVerifyList);
            HttpHeaders headers = new HttpHeaders();

            String fileName = URLEncoder.encode("库存盘点单", String.valueOf(StandardCharsets.UTF_8));

            headers.setContentDispositionFormData("attachment;filename=" ,fileName + ".xlsx");
            //headers.setContentDispositionFormData("attachment", fileName);
            headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);

            ResponseEntity<byte[]> res = new ResponseEntity<>(out.toByteArray(), headers, HttpStatus.CREATED);

            out.close();
            //将输出流转换成字节数组，并将其封装为ResponseEntity返回
            return res;

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
