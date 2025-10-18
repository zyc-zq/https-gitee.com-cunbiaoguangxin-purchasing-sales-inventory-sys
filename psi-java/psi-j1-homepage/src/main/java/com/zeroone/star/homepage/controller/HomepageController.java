package com.zeroone.star.homepage.controller;

import com.zeroone.star.project.query.j1.homepage.OmyDailyTotalQuery;
import com.zeroone.star.project.dto.j1.homepage.OmyDailyTotalDto;
import com.zeroone.star.project.dto.j1.homepage.WareHouseRoomDataDto;
import com.zeroone.star.project.j1.homepage.HomepageApis;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/homepage")
@Api("首页")
public class HomepageController implements HomepageApis {
    @GetMapping("/data-overview-omy")
    @Override
    @ApiOperation(value = "获取数据概览板块的付款单统计表各项数据",notes = "需要传入统计日期范围的起始和结束日期")
    @ApiImplicitParam("日期范围")
    public JsonVO<List<OmyDailyTotalDto>> queryOmyTotalDailySum (@RequestBody OmyDailyTotalQuery query) {
        return null;
    }

    @GetMapping("/data-overview-room")
    @Override
    @ApiOperation(value = "获取各仓库库存数量")
    public JsonVO<List<WareHouseRoomDataDto>> queryWareHouseRoomData() {
        return null;
    }

    @GetMapping("/data-overview-omy")
    @Override
    @ApiImplicitParam("日期范围")
    public JsonVO<List<ImyCountsDTO>> queryImyCounts () {
        return null;
    }

    @GetMapping("/query-show-omy")
    @Override
    @ApiOperation(value = "获取数据概览板块的收款单统计表各项数据")
    public JsonVO<List<ImyCountsDTO>> queryImyCounts () {
        return null;
    }

    @GetMapping("/query-show-Imy")
    @Override
    @ApiOperation(value = "获取数据概览板块的销售退货单统计表各项数据")
    public JsonVO<List<SreCountsDTO>> querySreCounts () {
        return null;
    }
}
