package com.zeroone.star.homepage.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.zeroone.star.homepage.entity.SellInfo;
import com.zeroone.star.homepage.mapper.AccountInfoMapper;
import com.zeroone.star.homepage.mapper.SellInfoMapper;
import com.zeroone.star.homepage.service.ISellInfoService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zeroone.star.project.dto.j1.homepage.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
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
@Slf4j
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
        String today = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        DataStastics todayStatics = getStatics(today);
        String yesterday = LocalDateTime.now().minusDays(1).format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        DataStastics yesterdayStatics = getyesterdayStatics(yesterday);
        // 组装数据
        DataStatisticsDTO dataStatisticsDTO = convertStatisticsDTO(todayStatics,yesterdayStatics);
        return dataStatisticsDTO;
    }

    private DataStastics getStatics(String today){
        // 获取今日 销售额 和 销售量
        DailySalesStats dailySalesStats = sellInfoMapper.selectDailySales(today);
        // 毛利
        BigDecimal dailyGross = sellInfoMapper.getDailyGrossAmount(today);
        // 资金收入
        BigDecimal dailyIncome = accountInfoMapper.getDailyIncome(today);
        DataStastics todayStatics = new DataStastics(
                dailySalesStats.getDailySalesQuantity() == null ? 0 : dailySalesStats.getDailySalesQuantity(),
                dailySalesStats.getDailySalesAmount() == null ? BigDecimal.ZERO : dailySalesStats.getDailySalesAmount(),
                dailyGross == null ? BigDecimal.ZERO : sellInfoMapper.getDailyGrossAmount(today),
                dailyIncome == null ? BigDecimal.ZERO : accountInfoMapper.getDailyIncome(today)
        );
        return todayStatics;
    }

    private DataStastics getyesterdayStatics(String yesterday){
        // 从redis中拿数据
        String yesterdayData = redisTemplate.opsForValue().get(DataStatisticsRedisKey + "_" + yesterday);
        DataStastics yesterdayStatics;
        if(yesterdayData == null){
            yesterdayStatics = getStatics(yesterday);
            String redisData = yesterdayStatics.getCount() + "_" + yesterdayStatics.getSales().toString()
                    + "_" + yesterdayStatics.getGross() + "_" + yesterdayStatics.getIncome();
            redisTemplate.opsForValue().set(DataStatisticsRedisKey + "_" + yesterday, redisData);
//            log.info("查出来的数据：{}", yesterdayStatics);
        }else{
            // 格式是 count_sales_gross_income
            String[] split = yesterdayData.split("_");
//            log.info("从redis中获取数据1：{}", split);
            yesterdayStatics = new DataStastics(
                    Integer.parseInt(split[0]),
                    new BigDecimal(split[1]),
                    new BigDecimal(split[2]),
                    new BigDecimal(split[3])
            );
//            log.info("从redis中获取数据2：{}", yesterdayStatics);
        }

        return yesterdayStatics;
    }


    private DataStatisticsDTO convertStatisticsDTO(DataStastics today, DataStastics yesterday){

        // 计算增幅
        String countRate = getRate(today.getCount(),yesterday.getCount());
        String incomeRate = getRate(today.getIncome().intValue(),yesterday.getIncome().intValue());
        String grossRate = getRate(today.getGross().intValue(),yesterday.getGross().intValue());
        String salesRate = getRate(today.getSales().intValue(),yesterday.getSales().intValue());
        // 组装数据
        DailyCount dailyCount = new DailyCount(today.getCount(), countRate);
        DailyIncome dailyIncome = new DailyIncome(today.getIncome(), incomeRate);
        DailySales dailySales1 = new DailySales(today.getSales().intValue(), salesRate);
        DailyGross dailyGross = new DailyGross(today.getGross().intValue(), grossRate);
        return new DataStatisticsDTO(dailySales1, dailyGross, dailyCount, dailyIncome);
    }

    private String getRate(Integer today, Integer yesterday){
        if(yesterday == 0){
            return "100";
        }
        return String.format("%.0f", today * 100.0 / yesterday);
    }

}
