package com.zeroone.star.purchase.service.impl;

import com.zeroone.star.project.dto.j3.purchase.PurchaseReturnGoodsDetailDTO;
import com.zeroone.star.purchase.DO.BreInfoDO;
import com.zeroone.star.purchase.mapper.BreInfoMapper;
import com.zeroone.star.purchase.service.IBreInfoService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

/**
 * <p>
 * 采购退货单详情 服务实现类
 * </p>
 *
 * @author 小夏
 * @since 2025-10-27
 */
@Service
public class BreInfoServiceImpl extends ServiceImpl<BreInfoMapper, BreInfoDO> implements IBreInfoService {

    /**
     * 注入BreInfoMapper
     *
     * @Author：xiaoliu
     */
    @Autowired
    private BreInfoMapper breInfoMapper;

    /**
     * @author xiaoliu
     * 获取采购退货商品详情DTO
     * @param id
     * @return
     */
    @Override
    public List<PurchaseReturnGoodsDetailDTO> getPurchaseReturnGoodsDetailDTO(String id) {

        // 调用breInfoMapper进行联表查询得到 PurchaseReturnGoodsDetailDTO
        if(!StringUtils.isNotBlank(id)){
            // 为空直接返回空
            return Collections.emptyList();
        }

        return breInfoMapper.selectPurchaseReturnGoodsDetail(id);
    }
}
