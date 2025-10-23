package com.zeroone.star.finance.controller;


import com.zeroone.star.project.dto.j8.finance.OtherIncomeImportResultDTO;
import com.zeroone.star.project.dto.j8.finance.ReOtherIncomeDTO;
import com.zeroone.star.project.j8.finance.OtherExpenseApis;
import com.zeroone.star.project.j8.finance.OtherIncomeApis;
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
@RequestMapping("/finance/otherIncome")
@Api(tags = "资金管理 - 其它收入单")
public class OtherIncomeController implements OtherIncomeApis {


    /**
     * 修改收入单
     *
     * @param dto 包含新增收入单所需数据的DTO对象
     * @return 新增记录的唯一ID
     */
    @PostMapping("/revise")
    @ApiOperation("修改收入单")
    public JsonVO<String> addIncome(@RequestBody ReOtherIncomeDTO dto) {
        // TODO: 注入Service，并调用其方法实现新增逻辑，并返回新记录的ID
        // 例如: String newId = service.createIncome(dto);
        //       return JsonVO.success(newId);
        return null;
    }
    /**
     * 删除其他支出单（可批量）
     *
     * @param ids 删除其他支出单的ids
     * @return 删除是否成功
     */
    @DeleteMapping("/batch-delete")
    @ApiOperation("批量删除收入单")
    public JsonVO<String> deleteIncomeForm(@RequestBody @ApiParam(value = "删除的id列表", required = true, example = "[\"1\" , \"2\" ]") List<String> ids) {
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
    public JsonVO<OtherIncomeImportResultDTO> importExpenseData(@RequestParam("file") MultipartFile file) {
        return null;
    }
}