package com.zeroone.star.purchase.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.zeroone.star.project.dto.j3.purchase.CheckOutReturnGoodsDTO;
import com.zeroone.star.project.dto.j3.purchase.PurchaseUpdateDTO;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.purchase.DO.BreDO;
import com.zeroone.star.purchase.mapper.BreMapper;
import com.zeroone.star.purchase.service.IBreService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import javax.validation.constraints.NotBlank;

/**
 * <p>
 * 采购退货单 服务实现类
 * </p>
 *
 * @author 小夏
 * @since 2025-10-27
 */
@Service
@RequiredArgsConstructor
public class BreServiceImpl extends ServiceImpl<BreMapper, BreDO> implements IBreService {
    private final BreMapper breMapper;
    /**
     * 更新 bre
     */
    public void updateBreDo(PurchaseUpdateDTO purchaseUpdateDTO) {
        BreDO breDO = new BreDO();
        String id = purchaseUpdateDTO.getPid();
        try {
            copy(purchaseUpdateDTO, breDO);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        this.update(breDO, new LambdaQueryWrapper<BreDO>().eq(BreDO::getId, id));
    }

    private void copy(PurchaseUpdateDTO purchaseUpdateDTO, BreDO breDO) {
        breDO.setSupplier(purchaseUpdateDTO.getSupplier());
        breDO.setNumber(purchaseUpdateDTO.getNumber());
        breDO.setTotal(purchaseUpdateDTO.getTotal_money());
        breDO.setActual(purchaseUpdateDTO.getActual());
        breDO.setMoney(purchaseUpdateDTO.getMoney());
        breDO.setCost(purchaseUpdateDTO.getCost());
        breDO.setAccount(purchaseUpdateDTO.getAccount());
        breDO.setPeople(purchaseUpdateDTO.getPeople());
        breDO.setLogistics(purchaseUpdateDTO.getLogistics());
        breDO.setFile(purchaseUpdateDTO.getFile());
        breDO.setData(purchaseUpdateDTO.getData());
    }

    @Override
    public JsonVO<Integer> checkOut(CheckOutReturnGoodsDTO checkOutReturnGoodsDTO) {
        @NotBlank String[] pids = checkOutReturnGoodsDTO.getPids();
        if (checkOutReturnGoodsDTO.getType() == 0){
            for (@NotBlank String pid : pids) {
                try {
                    breMapper.checkOut(pid);
                } catch (Exception e) {
                    throw new RuntimeException("核对失败");
                }
            }
        }

        if (checkOutReturnGoodsDTO.getType() == 1) {
            for (@NotBlank String pid : pids) {
                try {
                    breMapper.notCheckOut(pid);
                } catch (Exception e) {
                    throw new RuntimeException("反核对失败");
                }
            }
        }
        return JsonVO.success(1);
    }
}
