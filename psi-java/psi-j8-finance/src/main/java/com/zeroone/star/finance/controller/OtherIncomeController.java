package com.zeroone.star.finance.controller;

import com.zeroone.star.project.dto.j8.finance.AddOtherIncomeDTO;
import com.zeroone.star.project.dto.j8.finance.OtherIncomeDTO;
import com.zeroone.star.project.dto.j8.finance.OtherIncomeDetailDTO;
import com.zeroone.star.project.j8.finance.OtherIncomeApis;
import com.zeroone.star.project.query.j8.finance.OtherIncomeQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 其它收入单的Controller层
 */
@RestController
@RequestMapping("/finance/otherincome")
@Api(tags = "资金管理 - 其它收入单")
public class OtherIncomeController implements OtherIncomeApis {

    /**
     * 1. 获取收入单列表（支持条件查询 + 分页）
     *
     * @param query 查询条件对象
     * @return 分页的收入单列表
     */
    @PostMapping("/list")
    @ApiOperation("获取其它收入单列表")
    @Override
    public JsonVO<List<OtherIncomeDTO>> getIncomeList(@RequestBody OtherIncomeQuery query) {
        // TODO: 注入Service，并调用其方法实现查询逻辑（分页、条件查询）
        // 例如: return service.listIncomes(query);
        return null;
    }

    /**
     * 2. 获取指定收入单详情
     *
     * @param id 收入单的唯一ID
     * @return 指定ID的收入单详细信息
     */
    @GetMapping("/{id}")
    @ApiOperation("获取收入单详情")
    @Override
    public JsonVO<OtherIncomeDetailDTO> getDetailIncomeById(@PathVariable String id) {
        // TODO: 注入Service，并调用其方法实现根据ID查询详情的逻辑
        // 例如: return service.getIncomeDetail(id);
        return null;
    }

    /**
     * 3. 新增收入单
     *
     * @param dto 包含新增收入单所需数据的DTO对象
     * @return 新增记录的唯一ID
     */
    @PostMapping("/add")
    @ApiOperation("新增收入单")
    @Override
    public JsonVO<String> addIncome(@RequestBody AddOtherIncomeDTO dto) {
        // TODO: 注入Service，并调用其方法实现新增逻辑，并返回新记录的ID
        // 例如: String newId = service.createIncome(dto);
        //       return JsonVO.success(newId);
        return null;
    }
}
