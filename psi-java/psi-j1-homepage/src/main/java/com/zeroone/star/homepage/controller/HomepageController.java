package com.zeroone.star.homepage.controller;

import com.zeroone.star.homepage.service.IImyService;
import com.zeroone.star.homepage.service.ISreService;
import com.zeroone.star.project.ImyOfJson;
import com.zeroone.star.project.SreOfJson;
import com.zeroone.star.project.dto.j1.homepage.ImyCountsDTO;
import com.zeroone.star.project.dto.j1.homepage.SreCountsDTO;
import com.zeroone.star.project.query.j1.homepage.OmyDailyTotalQuery;
import com.zeroone.star.project.dto.j1.homepage.OmyDailyTotalDto;
import com.zeroone.star.project.dto.j1.homepage.WareHouseRoomDataDto;
import com.zeroone.star.project.j1.homepage.HomepageApis;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.project.dto.j1.homepage.CommonMenuDTO;
import com.zeroone.star.project.dto.j1.homepage.DataStatisticsDTO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;
import com.zeroone.star.project.query.j1.homepage.SalesDailyTotalQuery;
import com.zeroone.star.project.query.j1.homepage.PurchaseReturnDailyTotalQuery;
import com.zeroone.star.project.dto.j1.homepage.SalesDailyTotalDTO;
import com.zeroone.star.project.dto.j1.homepage.PurchaseReturnDailyTotalDTO;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/homepage")
@Api(tags="首页面板")
public class HomepageController implements HomepageApis {
    @GetMapping("/data-overview-omy")
    @Override
    @ApiOperation(value = "付款单",produces = "application/json",notes = "需要传入统计日期范围的起始和结束日期")
    @ApiImplicitParam(value = "日期范围",required = true)
    public JsonVO<List<OmyDailyTotalDto>> queryOmyTotalDailySum (@RequestBody  OmyDailyTotalQuery query) {
        return null;
    }

    @GetMapping("/data-overview-room")
    @Override
    @ApiOperation(value = "库存数据",produces = "application/json")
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

    @Resource
    IImyService iImyService;
    /**
     * 收款单
     * @author MRME39
     * @return 响应的数据
     */
    @GetMapping("/query-show-omy")
    @ApiOperation(value = "收款单")
    @Override
    public JsonVO<ImyOfJson> queryimyCounts() {
        ImyOfJson responseData = new ImyOfJson();
        responseData.setType("收款单");
        List<ImyCountsDTO> imycounts = iImyService.Imycounts();
        // 响应数据校验
        if (imycounts == null) {
            return JsonVO.success(responseData);
        }
        // 验证响应数据的完整性，如果有null就fail
        for (ImyCountsDTO dto : imycounts) {
            if (dto.getDate() == null || dto.getValue() == null) {
                return JsonVO.fail(responseData);
            }
        }
        responseData.setList(imycounts);
        return JsonVO.success(responseData);
    }

    @Resource
    ISreService iSreService;

    /**
     * 销售退货单
     * @author MRME39
     * @return 响应的数据
     */
    @GetMapping("/query-show-Imy")
    @Override
    @ApiOperation(value = "销售退货单")
    public JsonVO<SreOfJson> querySreCounts(){
        SreOfJson responseData = new SreOfJson();
        responseData.setType("销售退货单");
        List<SreCountsDTO> srecounts = iSreService.Srecounts();
        // 响应数据校验
        if (srecounts == null) {
            return JsonVO.success(responseData);
        }
        // 验证响应数据的完整性，如果有null就fail
        for (SreCountsDTO dto : srecounts) {
            if (dto.getDate() == null || dto.getValue() == null) {
                return JsonVO.fail(responseData);
            }
        }
        responseData.setList(srecounts);
        return JsonVO.success(responseData);
    }

    /**
     * 获取 数据概览 销售单统计表 数据
     * @author Altolia
     * @param query
     * @return
     */

    @GetMapping("/query-overview-sales")
    @ApiOperation(value = "销售单")
    @Override
    public JsonVO<List<SalesDailyTotalDTO>> querySalesDailyTotal(@Valid SalesDailyTotalQuery query) {
        return null;
    }

    /**
     * 获取 数据概览 采购退货单统计表 数据
     * @author Altolia
     * @param query
     * @return
     */
    @GetMapping("/query-overview-purchase-return")
    @ApiOperation(value = "采购退货单")
    @Override
    public JsonVO<List<PurchaseReturnDailyTotalDTO>> queryPurchaseReturnDailyTotal(@Valid PurchaseReturnDailyTotalQuery query) {
        return null;
    }


}
