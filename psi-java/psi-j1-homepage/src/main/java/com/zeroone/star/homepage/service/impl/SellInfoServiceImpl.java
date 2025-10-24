package com.zeroone.star.homepage.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.zeroone.star.homepage.entity.SellInfo;
import com.zeroone.star.homepage.mapper.AccountInfoMapper;
import com.zeroone.star.homepage.mapper.SellInfoMapper;
import com.zeroone.star.homepage.service.ISellInfoService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zeroone.star.project.dto.j1.homepage.DailyIncome;
import com.zeroone.star.project.dto.j1.homepage.DailySalesStats;
import com.zeroone.star.project.dto.j1.homepage.DataStatisticsDTO;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static java.time.LocalTime.now;

/**
 * <p>
 * 销售单详情 服务实现类
 * </p>
 *
 * @author heavydrink
 * @since 2025-10-22
 */
@Service
public class SellInfoServiceImpl extends ServiceImpl<SellInfoMapper, SellInfo> implements ISellInfoService {

    @Resource
    private AccountInfoMapper accountInfoMapper;
    @Resource
    private SellInfoMapper sellInfoMapper;

    @Transactional
    @Override
    public DataStatisticsDTO getDataStatisticsDTO() {
        String today = LocalDateTime.now().toString();
        String yesterday = LocalDateTime.now().minusDays(1).toString();
        // 获取今日
        DailySalesStats dailySales = sellInfoMapper.selectDailySales(today);
        // 获取昨日
        DailySalesStats yesterdaySales = sellInfoMapper.selectDailySales(yesterday);
        // 计算毛利
        BigDecimal dailyGrossAmount = sellInfoMapper.getDailyGrossAmount(today);
        BigDecimal yesterdayGrossAmount = sellInfoMapper.getDailyGrossAmount(yesterday);
        // 获取日资金收入
        BigDecimal dailyIncomeAmount = accountInfoMapper.getDailyIncome(today);
        BigDecimal yesterdayIncomeAmount = accountInfoMapper.getDailyIncome(yesterday);

        // 组装数据 dailySalesQuantity
        String countRate = String.format("%.2f", dailySales.getDailySalesQuantity().divide(yesterdaySales.getDailySalesQuantity(), 2, BigDecimal.ROUND_HALF_UP));
        String incomeRate = String.format("%.2f", dailyIncomeAmount.divide(yesterdayIncomeAmount, 2, BigDecimal.ROUND_HALF_UP));
        DailyIncome dailyIncome = new DailyIncome(dailyIncomeAmount, incomeRate);
        return null;
    }

}
