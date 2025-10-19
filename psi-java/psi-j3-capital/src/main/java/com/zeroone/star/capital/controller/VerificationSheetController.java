package com.zeroone.star.capital.controller;

import com.zeroone.star.project.dto.j3.capital.BillDTO;
import com.zeroone.star.project.dto.j3.capital.BillInfoDTO;
import com.zeroone.star.project.j3.capital.VerificationSheetApis;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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


    @Override
    public JsonVO<String> exportBillInfo(List<BillInfoDTO> billInfoDTOList) {
        return null;
    }

    @Override
    public JsonVO<String> exportBill(List<BillDTO> billDTOList) {
        return null;
    }
}
