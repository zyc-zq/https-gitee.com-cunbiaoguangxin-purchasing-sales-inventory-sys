package com.zeroone.star.homepage.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.zeroone.star.homepage.entity.SellInfo;
import com.zeroone.star.homepage.mapper.AccountInfoMapper;
import com.zeroone.star.homepage.mapper.SellInfoMapper;
import com.zeroone.star.homepage.service.ISellInfoService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zeroone.star.project.dto.j1.homepage.*;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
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

    String DataStatisticsRedisKey = "DataStatistics";

    @Resource
    private AccountInfoMapper accountInfoMapper;
    @Resource
    private SellInfoMapper sellInfoMapper;
    @Resource
    RedisTemplate<String, String> redisTemplate;


    @Transactional
    @Override
    public DataStatisticsDTO getDataStatisticsDTO() {
        String today = LocalDateTime.now().toString();

        // 获取今日 销售额 和 销售量
        DailySalesStats dailySalesStats = sellInfoMapper.selectDailySales(today);
        // 毛利
        BigDecimal dailyGross = sellInfoMapper.getDailyGrossAmount(today);
        // 资金收入
        BigDecimal dailyIncome = accountInfoMapper.getDailyIncome(today);
        DataStastics todayStatics = new DataStastics(
            dailySalesStats.getDailySalesQuantity(),
            dailySalesStats.getDailySalesAmount(),
            dailyGross,
            dailyIncome
        );
        // 得到昨天的数据
        String yesterday = LocalDateTime.now().minusDays(1).toString();
        DataStastics yesterdayStatics = getyesterdayStatics(yesterday);
        // 组装数据
        DataStatisticsDTO dataStatisticsDTO = convertStatisticsDTO(todayStatics,yesterdayStatics);
        return dataStatisticsDTO;
    }

    private DataStastics getyesterdayStatics(String yesterday){
        // 从redis中拿数据
        String yesterdayData = redisTemplate.opsForValue().get(DataStatisticsRedisKey + "_" + yesterday);
        Integer yesterdayCount;// 昨日销售笔数
        BigDecimal yesterdaySales;// 昨日销售额
        BigDecimal yesterdayGross;// 昨日毛利
        BigDecimal yesterdayIncome;// 昨日资金收入
        if(yesterdayData == null){
            DailySalesStats yesterdaySalesStats = sellInfoMapper.selectDailySales(yesterday);
            yesterdayCount = yesterdaySalesStats.getDailySalesQuantity();
            yesterdaySales = yesterdaySalesStats.getDailySalesAmount();
            yesterdayGross = sellInfoMapper.getDailyGrossAmount(yesterday);
            yesterdayIncome = accountInfoMapper.getDailyIncome(yesterday);
        }else{
            // 格式是 sales_gross_count_income
            String[] split = yesterdayData.split("_");
            yesterdaySales = new BigDecimal(split[0]);
            yesterdayGross = new BigDecimal(split[1]);
            yesterdayCount = Integer.parseInt(split[2]);
            yesterdayIncome = new BigDecimal(split[3]);
            // 数据缓存
            String redisData = yesterdaySales + "_" + yesterdayGross + "_" + yesterdayCount + "_" + yesterdayIncome;
            redisTemplate.opsForValue().set(DataStatisticsRedisKey + "_" + yesterday, redisData);
        }
        return new DataStastics(yesterdayCount, yesterdaySales, yesterdayGross, yesterdayIncome);
    }


    private DataStatisticsDTO convertStatisticsDTO(DataStastics today, DataStastics yesterday){

//        // 计算增幅
//        String countRate = null;
//        String incomeRate = null;
//        String grossRate = null;
//        String salesRate = null;
//
//        // 组装数据
//        DailyCount dailyCount = new DailyCount(dailySalesStats.getDailySalesQuantity(), countRate);
//        DailyIncome dailyIncome = new DailyIncome(dailyIncomeAmount, incomeRate);
//        DailySales dailySales1 = new DailySales(dailySalesStats.getDailySalesAmount().intValue(), salesRate);
//        DailyGross dailyGross = new DailyGross(dailyGrossAmount.intValue(), grossRate);
        return null;
    }

}
