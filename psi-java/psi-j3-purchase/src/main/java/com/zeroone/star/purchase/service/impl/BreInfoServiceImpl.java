package com.zeroone.star.purchase.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.zeroone.star.project.dto.j3.purchase.PurchaseUpdateDTO;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.purchase.DO.BreDO;
import com.zeroone.star.purchase.DO.BreInfoDO;
import com.zeroone.star.purchase.mapper.BreInfoMapper;
import com.zeroone.star.purchase.service.IBreInfoService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeansException;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;

/**
 * <p>
 * 采购退货单详情 服务实现类
 * </p>
 *
 * @author 小夏
 * @since 2025-10-27
 */
@Service
@RequiredArgsConstructor
public class BreInfoServiceImpl extends ServiceImpl<BreInfoMapper, BreInfoDO> implements IBreInfoService {
    private final BreServiceImpl breServiceImpl;
    /**
     * 更新采购退货单 实现
     * @param purchaseUpdateDTO 要更新的参数列表
     * @return 状态码 1成功 0失败
     * @author 景旭
     */
    public JsonVO<Integer> updateBreInfoDo(PurchaseUpdateDTO purchaseUpdateDTO) {
        String source = purchaseUpdateDTO.getPid();
        BreInfoDO breInfoDO = new BreInfoDO();
        try {
            copy(purchaseUpdateDTO, breInfoDO);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        try {
            this.update(breInfoDO, new LambdaQueryWrapper<BreInfoDO>().eq(BreInfoDO::getSource, source));
            breServiceImpl.updateBreDo(purchaseUpdateDTO);
        } catch (Exception e) {
            return JsonVO.fail(0);
        }
        return JsonVO.success(1);
    }

    private void copy(PurchaseUpdateDTO purchaseUpdateDTO, BreInfoDO breInfoDO) {
        //todo  所属ID
        breInfoDO.setSource(purchaseUpdateDTO.getPid());
        breInfoDO.setGoods(purchaseUpdateDTO.getGoods());
        breInfoDO.setAttr(purchaseUpdateDTO.getAttr());
        breInfoDO.setUnit(purchaseUpdateDTO.getUnit());
        breInfoDO.setWarehouse(purchaseUpdateDTO.getWarehouse());
        breInfoDO.setBatch(purchaseUpdateDTO.getBatch());
        breInfoDO.setMfd(LocalDate.from(purchaseUpdateDTO.getMfd()));
        breInfoDO.setPrice(purchaseUpdateDTO.getPrice());
        breInfoDO.setNums(purchaseUpdateDTO.getNums());
        breInfoDO.setSerial(null);

        BigDecimal dsc = purchaseUpdateDTO.getActual().subtract(purchaseUpdateDTO.getMoney());
        breInfoDO.setDsc(dsc);
        breInfoDO.setDiscount(dsc.divide(purchaseUpdateDTO.getActual(), 2, RoundingMode.HALF_UP));
        breInfoDO.setTotal(purchaseUpdateDTO.getTotal());
        breInfoDO.setTax(purchaseUpdateDTO.getTax());
        breInfoDO.setTat(purchaseUpdateDTO.getTat());
        breInfoDO.setTpt(purchaseUpdateDTO.getTpt());
        breInfoDO.setData(purchaseUpdateDTO.getData());
    }

}
