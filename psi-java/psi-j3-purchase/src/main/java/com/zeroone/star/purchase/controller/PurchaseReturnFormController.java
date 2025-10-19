package com.zeroone.star.purchase.controller;

import com.zeroone.star.project.j3.purchase.PurchaseReturnFormApis;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

/**
 * @Author: 小夏
 * @CreateTime: 2025-10-18
 * @Description: 采购退货单接口功能
 * @Version: 1.0
 */
@RestController
@RequestMapping("purchase-return-form")
@Api(tags = "采购管理-采购退货单")
public class PurchaseReturnFormController implements PurchaseReturnFormApis {
    @DeleteMapping("/delete")
    @ApiOperation(value = "删除采购退货单接口")
    public JsonVO deletePurchaseReturnForm(){
        return null;
    }
    
    @PutMapping("/update")
    @ApiOperation(value = "更新采购退货单接口")
    public JsonVO updatePurchaseReyurnForm(){
        return null;
    }
    
    @PostMapping("/checkout")
    @ApiOperation(value = "核对和反核对接口")
    public JsonVO checkOut(){
        return null;
    }
}
