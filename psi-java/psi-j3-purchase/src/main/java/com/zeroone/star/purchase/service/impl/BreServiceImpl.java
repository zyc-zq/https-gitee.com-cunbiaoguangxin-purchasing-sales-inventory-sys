package com.zeroone.star.purchase.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.zeroone.star.project.dto.j3.purchase.PurchaseUpdateDTO;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.purchase.DO.BreDO;
import com.zeroone.star.purchase.mapper.BreMapper;
import com.zeroone.star.purchase.service.IBreService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 采购退货单 服务实现类
 * </p>
 *
 * @author 小夏
 * @since 2025-10-27
 */
@Service
public class BreServiceImpl extends ServiceImpl<BreMapper, BreDO> implements IBreService {

    public void updateBreDo(PurchaseUpdateDTO purchaseUpdateDTO) {
        BreDO breDO = new BreDO();
        String source = purchaseUpdateDTO.getPid();
        copy(purchaseUpdateDTO, breDO);
        try {
            this.update(breDO, new LambdaQueryWrapper<BreDO>().eq(BreDO::getSource, source));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void copy(PurchaseUpdateDTO purchaseUpdateDTO, BreDO breDO) {
        breDO.setSource(purchaseUpdateDTO.getPid());
        breDO.setFrame(null);
        breDO.setSupplier(null);
        breDO.setTime(purchaseUpdateDTO.getTime());
        breDO.setNumber(purchaseUpdateDTO.getNumber());
        double total = purchaseUpdateDTO.getTotal_money().doubleValue();
        breDO.setTotal(total);
        double actual = purchaseUpdateDTO.getActual().doubleValue();
        breDO.setActual(actual);
        double money = purchaseUpdateDTO.getMoney().doubleValue();
        breDO.setMoney(money);
        double cost = purchaseUpdateDTO.getCost().doubleValue();
        breDO.setCost(cost);
        breDO.setAccount(purchaseUpdateDTO.getAccount());
        breDO.setPeople(purchaseUpdateDTO.getPeople());
        breDO.setLogistics(purchaseUpdateDTO.getLogistics());
        breDO.setFile(purchaseUpdateDTO.getFile());
        breDO.setData(purchaseUpdateDTO.getData_bre());
    }
}
