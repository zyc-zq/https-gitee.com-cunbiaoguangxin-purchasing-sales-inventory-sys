package com.zeroone.star.capital.controller;

import com.zeroone.star.project.dto.j3.capital.PendingWriteOffDTO;
import com.zeroone.star.project.dto.j3.capital.WrittenOffDTO;
import com.zeroone.star.project.dto.j3.capital.WrittenOffReportDTO;
import com.zeroone.star.project.j3.capital.VerificationSheetApis;
import com.zeroone.star.project.query.j3.capital.PendingWriteOffQuery;
import com.zeroone.star.project.query.j3.capital.WrittenOffQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @Author: 小夏
 * @CreateTime: 2025-10-18
 * @Description: 核销单接口功能
 * @Version: 1.0
 */
@RestController
@RequestMapping("verification-sheet")
@Api(tags = "资金管理-核销单")
public class VerificationSheetController implements VerificationSheetApis {

    /**
     * 获取待核销单列表
     *
     * @param query 查询参数
     * @return 待核销单列表
     * @author: 简单点
     * @date: 2025/10/19
     */
    @Override
    @GetMapping("/list/pending-write-off")
    @ApiOperation("获取待核销单列表")
    public JsonVO<List<PendingWriteOffDTO>> listPendingWriteOff(@ModelAttribute PendingWriteOffQuery query) {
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
    @GetMapping("/list/written-off")
    @ApiOperation("获取核销单列表")
    public JsonVO<List<WrittenOffDTO>> listWrittenOff(@ModelAttribute WrittenOffQuery query) {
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
    @GetMapping("/list/written-off-report")
    @ApiOperation("获取核销单报表")
    public JsonVO<List<WrittenOffReportDTO>> listWrittenOffReport(@ModelAttribute WrittenOffQuery query) {
        return null;
    }
}

