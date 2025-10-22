package com.zeroone.star.project.j3.purchase;

import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.project.dto.j3.purchase.PurchaseOrderAddDTO;
import com.zeroone.star.project.dto.j3.purchase.PurchaseOrderUpdateDTO;
import org.springframework.http.ResponseEntity;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j3.purchase.PurchaseNoteGenerateDataDTO;
import com.zeroone.star.project.dto.j3.purchase.PurchaseOrderDetailDTO;
import com.zeroone.star.project.dto.j3.purchase.PurchaseOrderListDTO;
import com.zeroone.star.project.query.j3.purchase.PurchaseOrderQuery;
import java.util.List;

import com.zeroone.star.project.dto.j3.purchase.PurchaseOrderBorDTO;
import org.springframework.web.multipart.MultipartFile;

/**
 * @Author:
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

    ResponseEntity<byte[]> exportPurchaseOrderDetailReport(List<String> ids);

    /**
     * 查询采购订单列表
     * @param query
     * @return
     */
    JsonVO<PageDTO<PurchaseOrderListDTO>> listPurchaseOrders(PurchaseOrderQuery query);

    /**
     * 获取指定订单详情
     * @param id
     * @return
     */
    JsonVO<PurchaseOrderDetailDTO> getDetailPurchaseOrder(String id);

    /**
     * 获取生成采购单数据
     * @param dto
     * @return
     */
    JsonVO<PurchaseNoteGenerateDataDTO> generatePurchaseData(PurchaseNoteGenerateDataDTO dto);

    /**
     * 审核/反审核(支持批量)
     * @param parm
     * @return
     */
    JsonVO<String> batchApprovePurchaseOrders(List<Long> parm);


    /**
     * 导入数据
     * @param file
     * @return
     */
    JsonVO<String> importBor(MultipartFile file);

    /**
     * 导出简单报表
     * @param purchaseOrderBorDTOList
     * @return
     */
    ResponseEntity<byte[]> exportBor(List<PurchaseOrderBorDTO> purchaseOrderBorDTOList);
}
