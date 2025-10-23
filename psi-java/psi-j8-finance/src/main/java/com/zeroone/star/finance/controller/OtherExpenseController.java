package com.zeroone.star.finance.controller;

import com.zeroone.star.project.dto.j8.finance.OtherExpenseDTO;
import com.zeroone.star.project.j8.finance.OtherExpenseApis;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/finance/otherExpense")
@Api(tags = "资金管理 - 其他支出单")
public class OtherExpenseController implements OtherExpenseApis {
    /**
     * 新增支出单
     */
    @PostMapping("/add")
    @ApiOperation("新增支出单")
    @Override
    public JsonVO<String> addOtherExpense(@RequestBody OtherExpenseDTO otherExpense) {
        return null;
    }

    /**
     * 修改支出单
     */
    @PutMapping("/update")
    @ApiOperation("修改支出单")
    @Override
    public JsonVO<String> updateOtherExpense(@RequestBody OtherExpenseDTO otherExpense) {
        return null;
    }

    /**
     * 审核/反审核支出单（支持批量）
     */
    @PostMapping("/examine")
    @ApiOperation("审核/反审核支出单（支持批量）")
    @Override
    public JsonVO<String> examineOtherExpense(
            @RequestBody
            @ApiParam(value = "支出单id列表", required = true, example = "[\"1\",\"2\"]")
            List<String> ids) {
        return null;
    }
}
