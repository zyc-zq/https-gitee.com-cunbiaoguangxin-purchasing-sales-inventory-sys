package com.zeroone.star.finance.controller;

import com.zeroone.star.project.dto.j8.finance.OtherExpenseDTO;
import com.zeroone.star.project.dto.j8.finance.OtherExpenseDetailDTO;
import com.zeroone.star.project.j8.finance.OtherExpenseApis;
import com.zeroone.star.project.query.j8.finance.OtherExpenseQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/finance/otherexpense")
@Api(tags = "资金管理 - 其它支出单")
public class OtherExpenseController implements OtherExpenseApis {

    /**
     * 获取支出单列表（支持条件 + 分页）
     */
    @PostMapping("/list")
    @ApiOperation("获取其它支出单列表")
    public JsonVO<List<OtherExpenseDTO>> getExpenseList(@RequestBody OtherExpenseQuery query) {
        // TODO: 查询逻辑（分页、条件查询）
        return null;
    }

    /**
     * 根据ID获取支出单详情
     */
    @GetMapping("/{id}")
    @ApiOperation("获取支出单详情")
    public JsonVO<OtherExpenseDetailDTO> getDetailExpenseById(@PathVariable String id) {
        // TODO: 查询详情逻辑
        return null;
    }
}
