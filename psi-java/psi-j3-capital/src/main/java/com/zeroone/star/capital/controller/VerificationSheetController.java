package com.zeroone.star.capital.controller;

import com.zeroone.star.project.dto.j3.capital.VerificationAuditDTO;
import com.zeroone.star.project.dto.j3.capital.VerificationBatchDeleteDTO;
import com.zeroone.star.project.j3.capital.VerificationSheetApis;
import com.zeroone.star.project.query.j3.capital.VerificationBillWrittenQuery;
import com.zeroone.star.project.query.j3.capital.VerificationPendingBillQuery;
import com.zeroone.star.project.query.j3.capital.VerificationImportQuery;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.project.vo.j3.capital.BatchOperateResultVO;
import com.zeroone.star.project.vo.j3.capital.ImportResultVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import com.zeroone.star.project.dto.j3.capital.VerificationSheetAddDTO;
import com.zeroone.star.project.dto.j3.capital.VerificationSheetDTO;
import com.zeroone.star.project.dto.j3.capital.VerificationSheetModifyDTO;
import com.zeroone.star.project.vo.j3.capital.VerificationSheetAddVO;
import com.zeroone.star.project.vo.j3.capital.VerificationSheetModifyVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j3.capital.VerificationSheetBillWrittenDTO;
import com.zeroone.star.project.dto.j3.capital.VerificationSheetPendingBillOffDTO;
import org.springframework.http.ResponseEntity;


/**
<<<<<<< HEAD
 * @Author: junjie
=======
 * @Author: a
>>>>>>> remotes/origin/j3-a
 * @CreateTime: 2025-10-18
 * @Description: 核销单接口功能
 * @Version: 1.0
 */
@RestController
@RequestMapping("/verification-sheet")
@Api(tags = "资金管理-核销单")
@Slf4j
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
    /**
     * 获取指定核销单详情
     * @param id 核销单id
     * @return JsonVO<VerificationSheetDTO>
     */
    @PostMapping("/bill/get")
    @ApiOperation(value = "获取核销单详情")
    @Override
    public JsonVO<VerificationSheetDTO> getVerificationSheetDetail(String id) {
        return null;
    }

    /**
     * 新增核销单
     * @param verificationSheetAddDTO 添加核销单数据
     * @return JsonVO<VerificationSheetAddVO>
     */
    @PostMapping("/bill/save")
    @ApiOperation(value = "新增核销单")
    @Override
    public JsonVO<VerificationSheetAddVO> addVerificationSheet(@RequestBody VerificationSheetAddDTO verificationSheetAddDTO) {
        return null;
    }
    /**
     * 修改核销单
     * @param verificationSheetModifyDTO 修改核销单数据
     * @return JsonVO<VerificationSheetModifyVO>
     */
    @PostMapping("/bill/update")
    @ApiOperation(value = "修改核销单")
    @Override
    public JsonVO<VerificationSheetModifyVO> updateVerificationSheet(@RequestBody VerificationSheetModifyDTO verificationSheetModifyDTO) {
        return null;}
    /**
     * 获取待核销单列表
     *
     * @param query 查询参数
     * @return 待核销单列表
     * @author: 简单点
     * @date: 2025/10/19
     */
    @Override
    @GetMapping("/list/pending-bills")
    @ApiOperation("获取需要核销的单列表")
    public JsonVO<PageDTO<VerificationSheetPendingBillOffDTO>> listPendingWriteOff(@ModelAttribute VerificationPendingBillQuery query) {
        return null;
    }



    /**
     * 获取核销单列表
     *
     * @param query 查询参数
     * @return 核销单列表
     * @author: 简单点
     * @date: 2025/10/19
     */
    @Override
    @GetMapping("/list/bill-written")
    @ApiOperation("获取核销单据列表")
    public JsonVO<PageDTO<VerificationSheetBillWrittenDTO>> listWrittenOff(@ModelAttribute VerificationBillWrittenQuery query) {
        return null;
    }



    /**
     * 获取核销单报表
     *
     * @param query 核销单查询参数
     * @return 核销单报表
     * @author: 简单点
     * @date: 2025/10/19
     */
    @Override
    @GetMapping("/report/detail-bills")
    @ApiOperation("导出详细报表")
    public ResponseEntity<byte[]> listWrittenOffReport(@ModelAttribute VerificationBillWrittenQuery query) {
        return null;
    }
}

