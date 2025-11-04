package com.zeroone.star.purchase.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.zeroone.star.project.dto.j3.purchase.CheckOutReturnGoodsDTO;
import com.zeroone.star.project.dto.j3.purchase.PurchaseUpdateDTO;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.purchase.DO.BreDO;
import com.zeroone.star.purchase.mapper.BreMapper;
import com.zeroone.star.purchase.service.IBreService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
     * 更新 bre 表
     */
    public void updateBreDo(PurchaseUpdateDTO purchaseUpdateDTO) {
        BreDO breDO = new BreDO();
        String id = purchaseUpdateDTO.getPid();
        try {
            BeanUtils.copyProperties(purchaseUpdateDTO, breDO);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        this.update(breDO, new LambdaQueryWrapper<BreDO>().eq(BreDO::getId, id));
    }

    /**
     * 审核和反审核的实现类
     */
    @Override
    @Transactional
    public JsonVO<Integer> checkOut(CheckOutReturnGoodsDTO checkOutReturnGoodsDTO) {
        String[] pids = checkOutReturnGoodsDTO.getPids();
        /*将所有订单核对*/
        if (checkOutReturnGoodsDTO.getType() == 0) {
            for (String pid : pids) {
                try {
                    if (StrUtil.isNotBlank(pid)) {
                        breMapper.checkOut(pid);
                    }
                    else return JsonVO.fail(0);
                } catch (Exception e) {
                    throw new RuntimeException("核对失败");
                }
            }
        }
        /*将所有订单反核对*/
        if (checkOutReturnGoodsDTO.getType() == 1) {
            for (String pid : pids) {
                try {
                    if (StrUtil.isNotBlank(pid)) {
                        breMapper.checkOut(pid);
                    }
                    else return JsonVO.fail(0);
                    breMapper.notCheckOut(pid);
                } catch (Exception e) {
                    throw new RuntimeException("反核对失败");
                }
            }
        }
        return JsonVO.success(1);
    }
}
