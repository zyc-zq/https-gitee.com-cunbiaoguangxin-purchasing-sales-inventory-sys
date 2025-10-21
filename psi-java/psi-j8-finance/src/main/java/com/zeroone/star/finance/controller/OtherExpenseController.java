package com.zeroone.star.finance.controller;


import com.zeroone.star.project.dto.j8.finance.OtherExpenseImportResultDTO;
import com.zeroone.star.project.j8.finance.OtherExpenseApis;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiParam;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 *其他支出单的controller层
 */
@RestController
@RequestMapping("/finance/otherExpenseForm")
@Api(tags = "其他支出单")
public class OtherExpenseController implements OtherExpenseApis {

    /**
     * 删除其他支出单（可批量）
     * @param ids 删除其他支出单的ids
     * @return
     */
    @DeleteMapping("/deleteOtherExpenseForm")
    @Override
    public JsonVO<List<String>> deleteExpenseForm(
            @RequestBody
            @ApiParam(value = "id列表",required = true,example = "[\"1\" , \"2\" ]")
            List<String> ids) {
        return null;
    }


    /**
     *
     * @param file 上传的Excel或CSV文件
     * @return JsonVO<OtherExpenseImportResultDTO> 上传文件的详情况
     */
    @PostMapping("/importOtherExpenseForm")
    @Override
    public JsonVO<OtherExpenseImportResultDTO> importExpenseData(@RequestParam("file") MultipartFile file) {
        return null;
    }
}