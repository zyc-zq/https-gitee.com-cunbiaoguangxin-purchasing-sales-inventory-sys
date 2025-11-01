package com.zeroone.star.homepage.service.impl;

import com.zeroone.star.homepage.entity.Buy;
import com.zeroone.star.homepage.mapper.BuyMapper;
import com.zeroone.star.homepage.service.IBuyService;
import com.zeroone.star.project.dto.j1.homepage.DV;
import com.zeroone.star.project.query.j1.homepage.PurchaseDailyTotalQuery;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import javax.annotation.Resource;
import java.util.ArrayList;

/**
 * <p>
 * 采购单详情 服务实现类
 * </p>
 *
 * @author zonk
 * @since 2025-11-1
 */
@Slf4j
@Service
public class BuyServiceImpl extends ServiceImpl<BuyMapper, Buy> implements IBuyService {
    @Resource
    BuyMapper buyMapper;

    @Override
    public ArrayList<DV> getPurchaseOrderStatistics(PurchaseDailyTotalQuery query) {
        ArrayList<DV> list = new ArrayList<>();
        //查数据库中采购单数据,封装为date和value对应的DV对象
        list = buyMapper.getPurchaseOrderStatistics(query.getStartDate(),query.getEndDate());
        if(CollectionUtils.isEmpty(list)){
            log.error("没有查到采购单数据");
            return list;
        }
        return list;
    }
}

