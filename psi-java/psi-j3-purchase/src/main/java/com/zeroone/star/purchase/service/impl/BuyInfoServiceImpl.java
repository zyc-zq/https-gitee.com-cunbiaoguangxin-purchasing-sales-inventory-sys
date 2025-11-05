package com.zeroone.star.purchase.service.impl;

import com.zeroone.star.purchase.DO.BuyInfoDO;
import com.zeroone.star.purchase.mapper.BuyInfoMapper;
import com.zeroone.star.purchase.service.IBuyInfoService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;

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
     * 批量查询采购单详情
     * author: 小阳
     */
    public List<BuyInfoDO> selectBatchByPids(List<String> ids) {
        return lambdaQuery().in(BuyInfoDO::getPid, ids).list();
    }
}
