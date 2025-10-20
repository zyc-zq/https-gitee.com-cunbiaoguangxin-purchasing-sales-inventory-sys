package com.zeroone.star.purchase.controller;

import com.zeroone.star.project.dto.j3.purchase.BreDTO;
import com.zeroone.star.project.dto.j3.purchase.BuyDTO;
import com.zeroone.star.project.j3.purchase.BuyApis;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @author TWTW
 * @version 1.0
 * 描述：采购单接口功能
 * @date 2025/10/20 16:32
 */
@RestController
@RequestMapping("purchase")
@Api(tags = "采购单")
public class BuyController implements BuyApis {

    /**
     * 获取生成采购退货单数据
     * buildBre 生成采购退单 传入一个ID, 返回一个采购退单
     *
     * @param buyId 采购单id
     * @return BreDTO 返回生成采购退货单数据
     */
    @Override
    @ApiOperation("获取生成采购退货单数据")
    @PostMapping("/getBuildBre")
    public JsonVO<BreDTO> getBuildBre(String buyId) {
        return null;
    }

    /**
     * 新增采购单
     * @return String
     */
    @Override
    @ApiOperation("新增采购单")
    @PostMapping("/addPurchase")
    public JsonVO<String> addPurchase(BuyDTO buyDTO){
        return JsonVO.success("");
    }

    /**
     * 删除采购单（支持批量）
     *
     * @param ids 采购单id
     * @return Strign
     */
    @Override
    @ApiOperation("删除采购单（支持批量）")
    @PostMapping("/deletePurchase")
    public JsonVO<String> deletePurchase(List<String> ids) {
        return null;
    }



}
