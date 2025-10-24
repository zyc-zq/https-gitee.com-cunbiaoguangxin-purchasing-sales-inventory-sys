package com.zeroone.star.homepage.service;

import com.zeroone.star.homepage.entity.AccountInfo;
import com.baomidou.mybatisplus.extension.service.IService;
import com.zeroone.star.project.dto.j1.homepage.DailyIncome;
import io.swagger.models.auth.In;

import java.math.BigDecimal;

/**
 * <p>
 * 资金详情 服务类
 * </p>
 *
 * @author heavydrink
 * @since 2025-10-22
 */
public interface IAccountInfoService extends IService<AccountInfo> {
    /**
     * 获取日资金收入
     * @return
     */
    BigDecimal getDailyIncome();

    /**
     * 获取昨日资金收入
     * @return
     */
    BigDecimal getYesterdayIncome();
}
