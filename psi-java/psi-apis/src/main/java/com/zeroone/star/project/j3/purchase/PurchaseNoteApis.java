package com.zeroone.star.project.j3.purchase;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j3.purchase.PurchaseNoteBuildDTO;
import com.zeroone.star.project.dto.j3.purchase.PurchaseNoteAddDTO;
import com.zeroone.star.project.dto.j3.purchase.PurchaseNoteInfoDTO;
import com.zeroone.star.project.dto.j3.purchase.PurchaseNoteListDTO;
import com.zeroone.star.project.query.j3.purchase.PurchaseNoteQuery;
import com.zeroone.star.project.vo.JsonVO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * @Author: 小夏
 * @CreateTime: 2025-10-18
 * @Description:采购单相关接口定义
 * @Version: 1.0
 */
public interface PurchaseNoteApis {

    /**
     * 获取采购单列表
     * @param query 查询参数
     * @return 采购单列表
     */
    JsonVO<PageDTO<PurchaseNoteListDTO>> listPurchaseNote(PurchaseNoteQuery query);

    /**
     * 获取采购单详情
     * @param id 采购单id
     * @return 采购单详情
     */
    JsonVO<PurchaseNoteInfoDTO> getPurchaseNoteInfo(String id);

    /**
     * 批量反审核采购单
     *
     * @param ids 采购单id
     * @return null
     */
    JsonVO<String> examineBatchOrNot(List<String> ids);

    /**
     * 导入采购单
     * @param excelFile excel文件
     * @return
     */
    JsonVO<String> importPurchaseNote(MultipartFile excelFile);

    /**
     * 导出采购单简易报表
     * @param ids 采购单id
     */
    ResponseEntity<byte[]> exportPurchaseNoteSimpleReport(List<String> ids);


    /**
     * 获取生成采购退货单数据
     *
     * @param buyId 采购单id
     * @return BreDTO 返回生成采购退货单数据
     */
    JsonVO<PurchaseNoteBuildDTO> getBuildBre(String buyId);
    /**
     *新增采购单
     *
     * @param purchaseNoteAddDTO 采购单参数
     * @return String
     */
    JsonVO<String> addPurchase( PurchaseNoteAddDTO purchaseNoteAddDTO);

    /**
     * 删除采购单（支持批量）
     *
     * @param ids 采购单id
     * @return Strign
     */
    JsonVO<String> deletePurchase(List<String> ids);


}
