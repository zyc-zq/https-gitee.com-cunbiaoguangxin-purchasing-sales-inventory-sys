package com.zeroone.star.project.j3.purchase;


import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j3.purchase.PurchaseNoteBuildDTO;
import com.zeroone.star.project.dto.j3.purchase.PurchaseNoteAddDTO;
import com.zeroone.star.project.dto.j3.purchase.PurchaseNoteInfoDTO;
import com.zeroone.star.project.dto.j3.purchase.PurchaseNoteListDTO;
import com.zeroone.star.project.query.j3.purchase.PurchaseNoteQuery;
import com.zeroone.star.project.vo.JsonVO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.multipart.MultipartFile;
import com.zeroone.star.project.dto.j3.purchase.RevisePurchaseDTO;
import com.zeroone.star.project.dto.j3.purchase.WriteOffDetailDTO;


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
     * 导入采购单
     * @author: 小阳
     * @param excelFile excel文件
     * @return
     */
    JsonVO<String> importPurchaseNote(MultipartFile excelFile);

    /**
     * 导出采购单简易报表
     * @author: 小阳
     * @param ids 采购单id
     */
    ResponseEntity<byte[]> exportPurchaseNoteSimpleReport(@RequestBody List<String> ids);


    /**
     * 导出采购单详细报表
     * @author: 小阳
     * @param ids
     * @return
     */
    ResponseEntity<byte[]> exportPurchaseNoteDetailReport(@RequestBody List<String> ids);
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
    JsonVO<String> addPurchase(@RequestBody PurchaseNoteAddDTO purchaseNoteAddDTO);

    /**
     * 删除采购单（支持批量）
     *
     * @param ids 采购单id
     * @return Strign
     */
    JsonVO<String> deletePurchase(@RequestBody List<String> ids);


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
