package com.zeroone.star.capital.controller;

import com.zeroone.star.project.dto.j3.capital.VerificationAuditDTO;
import com.zeroone.star.project.dto.j3.capital.VerificationBatchDeleteDTO;
import com.zeroone.star.project.j3.capital.VerificationSheetApis;
import com.zeroone.star.project.query.j3.capital.VerificationImportQuery;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.project.vo.j3.capital.BatchOperateResultVO;
import com.zeroone.star.project.vo.j3.capital.ImportResultVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

/**
 * @Author: junjie
 * @CreateTime: 2025-10-18
 * @Description: 核销单接口功能
 * @Version: 1.0
 */
@RestController
@RequestMapping("verification-sheet")
@Api(tags = "资金管理-核销单")
public class VerificationSheetController implements VerificationSheetApis {

    @ApiOperation(value = "批量审核与反审核核销单")
    @PostMapping("approve")
    @Override
    public JsonVO<BatchOperateResultVO> approve(@RequestBody VerificationAuditDTO dto) {
        // TODO: 实现审核逻辑
        return JsonVO.success(null);
    }


    @ApiOperation(value = "批量删除核销单")
    @DeleteMapping("delete-batch")
    @Override
    public JsonVO<BatchOperateResultVO> deleteBatch(@RequestBody VerificationBatchDeleteDTO dto) {
        // TODO: 实现批量删除逻辑
        return JsonVO.success(null);
    }

    @ApiOperation(value = "导入核销单数据")
    @PostMapping("import")
    @Override
    public JsonVO<ImportResultVO> importData(@RequestParam("file") MultipartFile file, VerificationImportQuery query) {
        // TODO: 实现导入逻辑
        return JsonVO.success(null);
    }
}
