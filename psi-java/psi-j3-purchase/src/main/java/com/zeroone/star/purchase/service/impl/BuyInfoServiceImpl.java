package com.zeroone.star.purchase.service.impl;

import com.zeroone.star.project.dto.j3.purchase.PurchaseNoteInfoDTO;
import com.zeroone.star.purchase.DO.BuyInfoDO;
import com.zeroone.star.purchase.mapper.BuyInfoMapper;
import com.zeroone.star.purchase.service.IBuyInfoService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.ZoneId;

/**
 * <p>
 * 采购单详情 服务实现类
 * </p>
 *
 * @author 小夏
 * @since 2025-10-27
 */
@Service
public class BuyInfoServiceImpl extends ServiceImpl<BuyInfoMapper, BuyInfoDO> implements IBuyInfoService {

    /**
     * 获取指定采购单详情
     * @param id
     * @return
     * @author: 加减法
     */
    @Override
    public PurchaseNoteInfoDTO getPurchaseNoteInfo(String id) {
        //根据id查询采购单详情
        BuyInfoDO buyInfoDO = this.getById(id);
        if(buyInfoDO == null){
            return null;
        }

        //转换DO到DTO
        PurchaseNoteInfoDTO purchaseNoteInfoDTO = new PurchaseNoteInfoDTO();
        // 基本字段映射
        purchaseNoteInfoDTO.setSource(buyInfoDO.getSource());
        purchaseNoteInfoDTO.setGoods(buyInfoDO.getGoods());
        purchaseNoteInfoDTO.setAttr(buyInfoDO.getAttr());
        purchaseNoteInfoDTO.setUnit(buyInfoDO.getUnit());
        purchaseNoteInfoDTO.setWarehouse(buyInfoDO.getWarehouse());
        purchaseNoteInfoDTO.setBatch(buyInfoDO.getBatch());
        purchaseNoteInfoDTO.setPrice(buyInfoDO.getPrice());
        purchaseNoteInfoDTO.setNums(buyInfoDO.getNums());
        purchaseNoteInfoDTO.setDiscount(buyInfoDO.getDiscount());
        purchaseNoteInfoDTO.setDsc(buyInfoDO.getDsc());
        purchaseNoteInfoDTO.setTotal(buyInfoDO.getTotal());
        purchaseNoteInfoDTO.setTax(buyInfoDO.getTax());
        purchaseNoteInfoDTO.setTat(buyInfoDO.getTat());
        purchaseNoteInfoDTO.setTpt(buyInfoDO.getTpt());
        purchaseNoteInfoDTO.setData(buyInfoDO.getData());
        purchaseNoteInfoDTO.setSerial(buyInfoDO.getSerial());

        // 处理生产日期时间戳转换
        if (buyInfoDO.getMfd() != null) {
            purchaseNoteInfoDTO.setMfd((int) (buyInfoDO.getMfd().atZone(ZoneId.systemDefault()).toEpochSecond()));
        }

        return purchaseNoteInfoDTO;
    }
}
