package com.zeroone.star.storemanagement.service.impl;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j2.store.InventoryVerifyListDTO;
import com.zeroone.star.project.dto.j2.store.OtherInListInfoDTO;
import com.zeroone.star.project.dto.j2.store.OtherOutListInfoDTO;
import com.zeroone.star.project.dto.j2.store.WarehouseStockDTO;
import com.zeroone.star.storemanagement.entity.GoodsDO;
import com.zeroone.star.storemanagement.mapper.AttrMapper;
import com.zeroone.star.storemanagement.mapper.GoodsMapper;
import com.zeroone.star.storemanagement.mapper.InventoryVerifyMapper;
import com.zeroone.star.storemanagement.service.InventoryVerifyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class InventoryVerifyServiceImpl implements InventoryVerifyService {

    @Autowired
    InventoryVerifyMapper inventoryVerifyMapper;

    @Autowired
    GoodsMapper goodsMapper;

    @Autowired
    AttrMapper attrMapper;

    /**
     * 获取盘盈单数据
     * @param inventoryVerifyList
     * @return
     */
    @Override
    public PageDTO<OtherInListInfoDTO> getInventoryPlus(InventoryVerifyListDTO inventoryVerifyList) {
        GoodsDO good = goodsMapper.selectGoodsById(inventoryVerifyList.getGoodId());

        //TODO 判断序列号是否存在，然后导入
        if(good.getSerial() == 1){

        }

        List<OtherInListInfoDTO> list= new ArrayList<>();

        List<WarehouseStockDTO> warehouses = inventoryVerifyList.getWarehouses();
        for (WarehouseStockDTO warehouse : warehouses) {
            String attrName = attrMapper.selectAttrNameById(warehouse.getAttrId());

            OtherInListInfoDTO otherInListInfoDTO = OtherInListInfoDTO.builder()
                    .goods(String.valueOf(inventoryVerifyList.getGoodId()))
                    .attr(attrName)
                    .unit(good.getUnit())
                    .warehouse(String.valueOf(Integer.parseInt(warehouse.getWarehouseId())))
                    .price(good.getBuy())
                    .nums(inventoryVerifyList.getInventoryDifference())
                    .total(inventoryVerifyList.getInventoryDifference().multiply(good.getBuy()))
                    .build();
            list.add(otherInListInfoDTO);
        }


        //TODO page分页不熟悉，尚未实现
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
        GoodsDO good = goodsMapper.selectGoodsById(inventoryVerifyList.getGoodId());

        //TODO 判断序列号是否存在，然后导入
        if(good.getSerial() == 1){

        }

        List<OtherOutListInfoDTO> list= new ArrayList<>();

        List<WarehouseStockDTO> warehouses = inventoryVerifyList.getWarehouses();
        for (WarehouseStockDTO warehouse : warehouses) {
            String attrName = attrMapper.selectAttrNameById(warehouse.getAttrId());

            OtherOutListInfoDTO otherOutListInfoDTO = OtherOutListInfoDTO.builder()
                    .goods(inventoryVerifyList.getGoodId())
                    .attr(attrName)
                    .unit(good.getUnit())
                    .warehouse(Integer.parseInt(warehouse.getWarehouseId()))
                    .price(good.getBuy())
                    .nums(inventoryVerifyList.getInventoryDifference())
                    .total(inventoryVerifyList.getInventoryDifference().multiply(good.getBuy()))
                    .build();
            list.add(otherOutListInfoDTO);
        }


        //TODO page分页不熟悉，尚未实现
        PageDTO<OtherOutListInfoDTO> page = new PageDTO<>();
        page.setRows(list);

        return page;
    }

    /**
     * 导出库存盘点单
     * @param inventoryVerifyList
     * @return
     */
    @Override
    public byte[] exportInventoryVerifyExcel(InventoryVerifyListDTO inventoryVerifyList) {
        return new byte[0];
    }
}
