package com.zeroone.star.homepage.controller;

import com.zeroone.star.project.query.j1.homepage.OmyDailyTotalQuery;
import com.zeroone.star.project.dto.j1.homepage.OmyDailyTotalDto;
import com.zeroone.star.project.dto.j1.homepage.WareHouseRoomDataDto;
import com.zeroone.star.project.j1.homepage.HomepageApis;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.project.dto.j1.homepage.CommonMenuDTO;
import com.zeroone.star.project.dto.j1.homepage.DataStatisticsDTO;
import com.zeroone.star.project.vo.j1.homepage.AccountBalanceVO;
import com.zeroone.star.project.vo.j1.homepage.BalanceVO;
import com.zeroone.star.project.vo.j1.homepage.ListVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/homepage")
@Api(tags="首页面板")
public class HomepageController implements HomepageApis {
    @GetMapping("/data-overview-omy")
    @Override
    @ApiOperation(value = "获取数据概览板块的付款单统计表各项数据",produces = "application/json",notes = "需要传入统计日期范围的起始和结束日期")
    @ApiImplicitParam(value = "日期范围",required = true)
    public JsonVO<List<OmyDailyTotalDto>> queryOmyTotalDailySum (@RequestBody  OmyDailyTotalQuery query) {
        return null;
    }

    @GetMapping("/data-overview-room")
    @Override
    @ApiOperation(value = "获取各仓库库存数量",produces = "application/json")
    public JsonVO<List<WareHouseRoomDataDto>> queryWareHouseRoomData() {
        return null;
    }

    /**
     * 数据统计
     * @author heavydrink
     * @return 响应的数据
     */
    @GetMapping("/query-data-statistics")
    @ApiOperation(value = "获取数据统计")
    @Override
    public JsonVO<DataStatisticsDTO> queryDataStatistics() {
        return null;
    }

    /**
     * 常用功能
     * @author heavydrink
     * @return 响应的数据
     */
    @GetMapping("/query-common-menus")
    @ApiOperation(value = "获取常用功能")
    @Override
    public JsonVO<List<CommonMenuDTO>> queryCommonMenus() {
        return null;
    }

    /**
     * 资产数据
     * @author Duuuuuu
     * @return 响应的数据
     */
    @GetMapping("/query-balance/sum")
    @ApiOperation("资产数据")
    @Override
    public JsonVO<ListVO<BalanceVO>> queryBalanceSum() {
        return null;
    }

    /**
     * 资金数据
     * @author Duuuuuu
     * @return 响应的数据
     */
    @GetMapping("/query-balance/account")
    @Override
    @ApiOperation("资金数据")
    public JsonVO<ListVO<AccountBalanceVO>> queryAccountBalance() {
        return null;
    }
}
