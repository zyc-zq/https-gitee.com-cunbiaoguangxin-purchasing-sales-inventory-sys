package com.zeroone.star.capital.controller;

import com.zeroone.star.project.j3.capital.VerificationSheetApis;
import io.swagger.annotations.Api;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
}
