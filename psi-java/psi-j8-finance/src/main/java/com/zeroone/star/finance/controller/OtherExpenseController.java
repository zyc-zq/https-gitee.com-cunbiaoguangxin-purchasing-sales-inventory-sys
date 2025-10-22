package com.zeroone.star.finance.controller;

import com.zeroone.star.project.dto.j8.finance.OtherExpenseDTO;
import com.zeroone.star.project.dto.j8.finance.OtherExpenseDetailDTO;

import com.zeroone.star.project.dto.j8.finance.OtherExpenseImportResultDTO;
import com.zeroone.star.project.j8.finance.OtherExpenseApis;
import com.zeroone.star.project.query.j8.finance.OtherExpenseQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * 其他支出单的controller层
 */
@RestController
@RequestMapping("/finance/otherexpense")
@Api(tags = "资金管理 - 其它支出单")
public class OtherExpenseController implements OtherExpenseApis {


    /**
     * 获取支出单列表（支持条件 + 分页）
     *
     * @param query 查询参数
     * @return 其它支出单列表
     */
    @PostMapping("/list")
    @ApiOperation("查询其它支出单列表")
    public JsonVO<List<OtherExpenseDTO>> getExpenseList(@RequestBody OtherExpenseQuery query) {
        // TODO: 查询逻辑（分页、条件查询）
        return null;
    }


    /**
     * 根据ID获取支出单详情
     *
     * @param id 查询ID
     * @return 支出单详情
     */
    @GetMapping("/{id}")
    @ApiOperation("查询支出单详情")
    public JsonVO<OtherExpenseDetailDTO> getDetailById(@PathVariable String id) {
        return null;
    }

    /**
     * 删除其他支出单（可批量）
     *
     * @param ids 删除其他支出单的ids
     * @return 删除是否成功
     */
    @DeleteMapping("/batch-delete")
    @ApiOperation("批量删除支出单")
    public JsonVO<String> deleteExpenseForm(@RequestBody @ApiParam(value = "删除的id列表", required = true, example = "[\"1\" , \"2\" ]") List<String> ids) {
        return null;
    }


    /**
     * 通过文件导入数据
     *
     * @param file 上传的Excel或CSV文件
     * @return JsonVO<OtherExpenseImportResultDTO> 上传文件的详情况
     */
    @PostMapping("/import")
    @ApiOperation("导入支出单数据(Excel/CSV)")
    public JsonVO<OtherExpenseImportResultDTO> importExpenseData(@RequestParam("file") MultipartFile file) {
        return null;
    }
}