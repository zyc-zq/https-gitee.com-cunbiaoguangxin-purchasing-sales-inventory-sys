package com.zeroone.star.project.j3.purchase;

import com.zeroone.star.project.dto.j3.purchase.BreAuditDTO;
import com.zeroone.star.project.dto.j3.purchase.BreDTO;
import com.zeroone.star.project.dto.j3.purchase.BreInfoDTO;
import com.zeroone.star.project.query.j3.purchase.BreAuditQuery;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.project.vo.j3.purchase.BatchOperateResultVO;
import com.zeroone.star.project.vo.j3.purchase.ImportResultVO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * @Author: 小夏
 * @CreateTime: 2025-10-18
 * @Description: 采购退货单相关接口
 * @Version: 1.0
 */
public interface PurchaseReturnFormApis {
    /**
     * 批量审核采购退货单
     * @param dto 审核DTO
     * @return 操作结果
     */
    JsonVO<BatchOperateResultVO> approve(BreAuditDTO dto);

    /**
     * 批量反审核采购退货单
     * @param dto 反审核DTO
     * @return 操作结果
     */
    JsonVO<BatchOperateResultVO> unapprove(BreAuditDTO dto);

    /**
     * 批量导入采购退货单
     * @param file 导入文件
     * @param query 导入查询参数
     * @return 导入结果
     */
    JsonVO<ImportResultVO> importData(MultipartFile file, BreAuditQuery query);

    /**
     * 批量导出采购退货单简单报表
     * @param breDTOList 导出采购退货单简单报表列表
     * @return 采购退货单简单信息
     */
    ResponseEntity<byte[]> exportBre(List<BreDTO> breDTOList);

    /**
     * 批量导出采购退货单详细报表
     * @param breInfoDTOList 导出采购退货单详细报表列表
     * @return 采购退货单详细信息
     */
    ResponseEntity<byte[]> exportBreInfo(List<BreInfoDTO> breInfoDTOList);
}
