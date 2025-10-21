package com.zeroone.star.project.j3.purchase;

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


}
