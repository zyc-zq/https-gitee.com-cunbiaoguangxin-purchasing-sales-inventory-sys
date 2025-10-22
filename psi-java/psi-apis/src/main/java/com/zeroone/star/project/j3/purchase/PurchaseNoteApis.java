package com.zeroone.star.project.j3.purchase;

import com.zeroone.star.project.dto.j3.purchase.RevisePurchaseDTO;
import com.zeroone.star.project.dto.j3.purchase.WriteOffDetailDTO;
import com.zeroone.star.project.vo.JsonVO;

import java.util.List;

/**
 * @Author: 小夏
 * @CreateTime: 2025-10-18
 * @Description:采购单相关接口定义
 * @Version: 1.0
 */
public interface PurchaseNoteApis {

    /***
     * 修改采购单
     * @return 采购单表
     */
    JsonVO<RevisePurchaseDTO> revisePurchase(RevisePurchaseDTO revisePurchaseDTO);

    /**
     * 核对反核对（可以批量）
     * @return 核销详情
     */
    JsonVO<WriteOffDetailDTO> verification(List<String> ids);

    /**
     * 审核反审核（可以批量）
     * @return 审核详情
     */
    JsonVO<WriteOffDetailDTO> audit(List<String> ids);
}
