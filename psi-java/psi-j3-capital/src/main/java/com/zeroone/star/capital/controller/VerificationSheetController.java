package com.zeroone.star.capital.controller;

import com.zeroone.star.capital.service.impl.VerificationSheetServiceImpl;
import com.zeroone.star.project.dto.j3.capital.VerificationSheetAddDTO;
import com.zeroone.star.project.dto.j3.capital.VerificationSheetDTO;
import com.zeroone.star.project.dto.j3.capital.VerificationSheetModifyDTO;
import com.zeroone.star.project.j3.capital.VerificationSheetApis;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.project.vo.j3.capital.VerificationSheetAddVO;
import com.zeroone.star.project.vo.j3.capital.VerificationSheetModifyVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * @Author: a
 * @CreateTime: 2025-10-18
 * @Description: 核销单接口功能
 * @Version: 1.0
 */
@RestController
@RequestMapping("/verification-sheet")
@Api(tags = "资金管理-核销单")
@Slf4j
public class VerificationSheetController implements VerificationSheetApis {

    @Resource
    VerificationSheetServiceImpl vsService;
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
        return null;
    }
}
