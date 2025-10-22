package com.zeroone.star.report.controller;

import com.zeroone.star.project.j8.finance.OtherExpenseApis;
import com.zeroone.star.project.j8.finance.TradeExpense;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/report")
@Api("报表管理 - 购销费用")
public class TradeExpenseController implements TradeExpense  {

    @GetMapping("/export")
    @ApiOperation("导出报表数据")
    public void exportReportData() {
        // TODO: 导出报表数据逻辑
    }


}