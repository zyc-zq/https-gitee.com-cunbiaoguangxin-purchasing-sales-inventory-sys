package com.zeroone.star.purchase.controller;

import com.zeroone.star.project.dto.j3.purchase.RevisePurchaseDTO;
import com.zeroone.star.project.dto.j3.purchase.WriteOffDetailDTO;
import com.zeroone.star.project.j3.purchase.PurchaseNoteApis;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import jdk.nashorn.internal.objects.annotations.Getter;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @Author: 小夏
 * @CreateTime: 2025-10-18
 * @Description: 采购单接口功能
 * @Version: 1.0
 */
@RestController
@RequestMapping("purchase-note")
@Api(tags = "采购管理-采购单")
public class PurchaseNoteController implements PurchaseNoteApis {


    /***
     * 修改采购单
     * @return 采购单表
     */
    @GetMapping("revise")
    @ApiOperation(value = "修改采购单")
    @Override
    public JsonVO<RevisePurchaseDTO> revisePurchase() {
        return null;
    }

    /**
     * 核对反核对（可以批量）
     * @return 核销详情
     */
    @GetMapping("verification")
    @ApiOperation(value = "核对/反核对(支持批量)")
    @Override
    public JsonVO<WriteOffDetailDTO> verification() {
        return null;
    }

    /**
     * 审核反审核（可以批量）
     * @return 审核详情
     */
    @GetMapping("audit")
    @ApiOperation(value = "审核/反审核(支持批量)")
    @Override
    public JsonVO<WriteOffDetailDTO> audit() {
        return null;
    }
}
