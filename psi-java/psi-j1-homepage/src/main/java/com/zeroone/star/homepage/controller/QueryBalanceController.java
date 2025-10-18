package com.zeroone.star.homepage.controller;


import com.zeroone.star.project.j1.homepage.QueryBalanceApis;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.project.vo.j1.homepage.AccountBalanceVO;
import com.zeroone.star.project.vo.j1.homepage.BalanceSumVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/query-balance")
@Api(tags = "查询资金")
public class QueryBalanceController implements QueryBalanceApis {

    @GetMapping("/sum")
    @ApiOperation("查询资产数据总和")
    @Override
    public JsonVO<BalanceSumVO> queryBalanceSum() {
        return null;
    }

    @GetMapping("/account")
    @Override
    @ApiOperation("查询资金数据")
    public JsonVO<List<AccountBalanceVO>> queryAccountBalance() {
        return null;
    }
}
