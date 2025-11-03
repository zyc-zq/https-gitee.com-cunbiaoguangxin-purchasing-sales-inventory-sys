package com.zeroone.star.purchase.service.impl;

import com.zeroone.star.project.dto.j3.purchase.PurchaseNoteGenerateDataDTO;
import com.zeroone.star.project.dto.j3.purchase.PurchaseNoteOtherGenerateDataDTO;
import com.zeroone.star.purchase.DO.*;
import com.zeroone.star.purchase.mapper.BorInfoMapper;
import com.zeroone.star.purchase.mapper.BuyInfoMapper;
import com.zeroone.star.purchase.mapper.BuyMapper;
import com.zeroone.star.purchase.mapper.GoodsMapper;
import com.zeroone.star.purchase.service.IBuyService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 采购单 服务实现类
 * </p>
 *
 * @author 小夏
 * @since 2025-10-27
 */
@Service
public class BuyServiceImpl extends ServiceImpl<BuyMapper, BuyDO> implements IBuyService {

    @Resource
    private BuyMapper buyMapper;
    @Resource
    private BuyInfoMapper buyInfoMapper;
    @Resource
    private GoodsMapper goodsMapper;
    @Resource
    private BorInfoMapper borInfoMapper;

    @Override
    public PurchaseNoteGenerateDataDTO generatePurchaseData(String id) {
        // 1. 用 bor_info.id 定位 → 拿到 buy_info 明细
        BuyInfoDO info = buyInfoMapper.selectById(id);
        if (info == null) throw new RuntimeException("明细行不存在");

        // 2. 用 buy_info.pid → 拿到 buy 抬头
        BuyDO buy = buyMapper.selectById(info.getPid());
        if (buy == null || !Boolean.TRUE.equals(buy.getExamine())) {
            throw new RuntimeException("主单不存在或未审核");
        }

        // 3. 用 buy_info.goods → 拿到 goods 辅助字段
        GoodsDO g = goodsMapper.selectById(info.getGoods());

        // 4. 构造返回 DTO（明细来自 buy_info，抬头来自 buy）
        PurchaseNoteGenerateDataDTO dto = new PurchaseNoteGenerateDataDTO();

        // 4.1 明细字段（来自 buy_info）——按 DTO 顺序
        dto.setGoods(info.getGoods());
        dto.setName(g == null ? "" : g.getName());
        dto.setSpec(g == null ? "" : g.getSpec());
        dto.setAttr(info.getAttr());
        dto.setWarehouse(info.getWarehouse());
        dto.setUnit(info.getUnit());
        dto.setBatch(info.getBatch());
        dto.setPrice(info.getPrice().toPlainString());
        dto.setNums(info.getNums().toPlainString());
        dto.setAmount(info.getTotal().toPlainString());
        dto.setTax(info.getTax().toPlainString());
        dto.setTat(info.getTat().toPlainString());
        dto.setTpt(info.getTpt().toPlainString());
        dto.setData(info.getData());

        // 4.2 抬头字段（来自 buy）——按 DTO 顺序
        PurchaseNoteOtherGenerateDataDTO header = new PurchaseNoteOtherGenerateDataDTO();
        header.setSupplier(buy.getSupplier());
        header.setTime(buy.getTime().toLocalDate().toString());
        header.setNumber(buy.getNumber());
        header.setTotal(buy.getTotal().toPlainString());
        header.setActual(buy.getActual().toPlainString());
        header.setMoney(buy.getMoney() == null ? "" : buy.getMoney().toPlainString());
        header.setCost(buy.getCost() == null ? "" : buy.getCost().toPlainString());
        header.setAccount(buy.getAccount());
        header.setPeople(buy.getPeople());
        header.setLogistics(buy.getLogistics());
        header.setFile(buy.getFile());
        header.setData(buy.getData());

        dto.setPurchaseNoteOtherGenerateDataDTO(header);
        return dto;
    }
}
