package com.zeroone.star.project.j3.purchase;

import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.project.dto.j3.purchase.PurchaseOrderAddDTO;
import com.zeroone.star.project.dto.j3.purchase.PurchaseOrderUpdateDTO;
import io.swagger.annotations.ApiOperation;
import org.springframework.http.ResponseEntity;

import java.util.List;

/**
 * @Author: 小夏
 * @CreateTime: 2025-10-18
 * @Description:采购订单相关接口定义
 * @Version: 1.0
 */
public interface PurchaseOrderApis {

    /**
     * 新增采购订单
     * @param purchaseOrderAddDTO 采购订单数据
     * @return 新增结果
     */
    JsonVO<String> addPurchaseOrder(PurchaseOrderAddDTO purchaseOrderAddDTO);


    /**
     * 修改采购订单
     * @param purchaseOrderUpdateDTO 采购订单数据
     * @return 修改结果
     */
    JsonVO<String> updatePurchaseOrder(PurchaseOrderUpdateDTO purchaseOrderUpdateDTO);

    /**
     * 删除采购订单
     * @param ids 采购订单id
     * @return 删除结果
     */
    JsonVO<String> deletePurchaseOrder(List<String> ids);
    /**
     * 导出采购订单详细报表
     * @param ids 采购订单id列表
     * @return ResponseEntity<byte[]> 文件流
     */
    @ApiOperation("导出采购订单详细报表")
    ResponseEntity<byte[]> exportPurchaseOrderDetailReport(List<String> ids);

}
