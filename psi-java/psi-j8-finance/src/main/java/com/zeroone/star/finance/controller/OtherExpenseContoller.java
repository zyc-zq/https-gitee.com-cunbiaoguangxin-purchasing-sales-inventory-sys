package com.zeroone.star.finance.controller;

import com.zeroone.star.project.dto.j8.finance.OtherExpenseDTO;
import com.zeroone.star.project.j8.finance.OtherExpenseApis;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.ApiParam;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

public class OtherExpenseContoller implements OtherExpenseApis {
    @Override
    public JsonVO<String> addOtherExpense(@RequestBody OtherExpenseDTO otherExpense) {
        return null;
    }

    @Override
    public JsonVO<String> updateOtherExpense(@RequestBody OtherExpenseDTO otherExpense) {
        return null;
    }

    @Override
    public JsonVO<String> examineOtherExpense(
            @RequestBody
            @ApiParam(value = "支出单id列表", required = true, example = "[\"1\",\"2\"]")
            List<String> ids) {
        return null;
    }
}
