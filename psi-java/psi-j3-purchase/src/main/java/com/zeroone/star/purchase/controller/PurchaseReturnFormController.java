package com.zeroone.star.purchase.controller;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j3.purchase.PurchaseReturnAddDTO;
import com.zeroone.star.project.dto.j3.purchase.PurchaseReturnDetailDTO;
import com.zeroone.star.project.dto.j3.purchase.PurchaseReturnListDTO;
import com.zeroone.star.project.j3.purchase.PurchaseReturnFormApis;
import com.zeroone.star.project.query.j3.purchase.PurchaseReturnQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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

    /**
     * @Author: xiaoliu
     * @CreateTime: 2025-10-20
     * 获取采购退货单列表（条件+分页）
     * @param purchaseReturnQuery
     * @return
     */
    @Override
    @GetMapping("/list")
    @ApiOperation(value= "获取采购退货单列表")
    public JsonVO<PageDTO<PurchaseReturnListDTO>> listPurchaseReturns(@RequestBody PurchaseReturnQuery purchaseReturnQuery) {
        return null;
    }

    /**
     * @Author: xiaoliu
     * @CreateTime: 2025-10-20
     * 获取采购退货单详情
     * @param id 采购退货单id
     * @return 采购退货单详情
     */
    @Override
    @GetMapping("/detail")
    @ApiOperation(value = "获取采购退货单详情")
    @ApiImplicitParam(name= "id",value = "采购退货单id",required = true,example = "1111212121212")
    public JsonVO<List<PurchaseReturnDetailDTO>> getPurchaseReturnDetail(String id) {
        return null;
    }

    /**
     * @Author: xiaoliu
     * @CreateTime: 2025-10-20
     * 新增采购退货单
     * @param purchaseReturnAddDTO 采购退货单详情
     * @return 采购退货单id
     */
    @Override
    @PostMapping("/add")
    @ApiOperation(value = "新增采购退货单")
    public JsonVO<Long> savePurchaseReturn(@RequestBody PurchaseReturnAddDTO purchaseReturnAddDTO) {
        return null;
    }

}
