package com.zeroone.star.project.j3.purchase;

import com.zeroone.star.project.dto.j3.purchase.PurchaseReturnDTO;
import com.zeroone.star.project.vo.JsonVO;

import java.util.List;

/**
 * @Author: 小夏
 * @CreateTime: 2025-10-18
 * @Description: 采购退货单相关接口
 * @Version: 1.0
 */
public interface PurchaseReturnFormApis {
    /**
     * 删除采购退货单接口
     * @param pid 需要删除的订单 id
     * @return 删除状态 0表示失败 1表示成功
     * */
    JsonVO<Integer> deletePurchaseReturnForm(List<Integer> pid);
    /**
     * 更新采购退货单接口
     * @param purchaseReturnDTO 前端更新之后的 DTO 对象
     * @return 在数据库的更新状态 0表示失败 1表示成功
     * */
    JsonVO<Integer> updatePurchaseReturnForm(PurchaseReturnDTO purchaseReturnDTO);
    /**
     * @param pid 需要核对或者反核对的订单
     * @return 核对或反核对之后的状态 0表示失败 1表示成功
     * */
    JsonVO<Integer> checkOut(List<Integer> pid);

}
