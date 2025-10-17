package com.zeroone.star.project.j1.homepage;

import com.zeroone.star.project.dto.j1.homepage.OmyDailyTotalQuery;
import com.zeroone.star.project.dto.j1.homepage.OmyTotalDailySumDto;
import com.zeroone.star.project.dto.j1.homepage.WareHouseRoomDataDto;
import com.zeroone.star.project.vo.JsonVO;

import java.time.LocalDate;
import java.util.List;

/**
 * <p>
 * 描述：首页面板
 * </p>
 *
 * @author heavydrink
 * @version 1.0.0
 */
public interface HomepageApis {
    /**
     * 首页-数据概览-付款单
     * 查询一段时间中，每天的付款单金额
     * @param query 日期范围
     * @return 每天付款单金额 的 列表
     * Fantasy-hv
     */
    JsonVO<List<OmyTotalDailySumDto>> queryOmyTotalDailySum(OmyDailyTotalQuery query);

    /**
     * 首页-数据概览-库存数据 查询接口
     * Fantasy-hv
     * @return 各仓库库存信息的列表
     */
    JsonVO<List<WareHouseRoomDataDto>> queryWareHouseRoomData();
}
