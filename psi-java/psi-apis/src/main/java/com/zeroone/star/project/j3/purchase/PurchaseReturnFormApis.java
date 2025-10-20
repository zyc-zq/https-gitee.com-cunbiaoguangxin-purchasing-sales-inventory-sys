package com.zeroone.star.project.j3.purchase;

import com.zeroone.star.project.dto.j3.purchase.DetailPurchaseReturnFormExportDTO;
import com.zeroone.star.project.dto.j3.purchase.PurchaseReturnFormImportDTO;
import com.zeroone.star.project.dto.j3.purchase.SimplePurchaseReturnFormExportDTO;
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
     * 批量导入采购退货单
     * @param purchaseReturnFormImportDTO 采购退货单导入数据对象
     * @return 导入结果
     */
    JsonVO<String> importPurchaseReturnForm(PurchaseReturnFormImportDTO purchaseReturnFormImportDTO);

    /**
     * 批量导出采购退货单简单报表
     * @param ids 导出采购退货单简单报表id列表
     * @return 采购退货单简单信息
     */
    JsonVO<SimplePurchaseReturnFormExportDTO> exportSimplePurchaseReturnForm(List<String> ids);

    /**
     * 批量导出采购退货单详细报表
     * @param ids 导出采购退货单详细报表id列表
     * @return 采购退货单详细信息
     */
    JsonVO<DetailPurchaseReturnFormExportDTO> exportDetailPurchaseReturnForm(List<String> ids);
}
