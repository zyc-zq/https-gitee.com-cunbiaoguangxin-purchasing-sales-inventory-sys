package com.zeroone.star.project.j3.capital;

import com.zeroone.star.project.dto.j3.capital.VerificationAuditDTO;
import com.zeroone.star.project.dto.j3.capital.VerificationBatchDeleteDTO;
import com.zeroone.star.project.query.j3.capital.VerificationImportQuery;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.project.vo.j3.capital.BatchOperateResultVO;
import com.zeroone.star.project.vo.j3.capital.ImportResultVO;
import org.springframework.web.multipart.MultipartFile;

/**
 * @Author: 小夏
 * @CreateTime: 2025-10-18
 * @Description:核销单相关接口定义
 * @Version: 1.0
 */
public interface VerificationSheetApis {

    /**
     * 批量审核核和反审核核销单
     * @param dto 反审核DTO
     * @return 操作结果
     */
    JsonVO<BatchOperateResultVO> approve(VerificationAuditDTO dto);

    /**
     * 批量删除核销单
     * @param dto 批量删除DTO
     * @return 操作结果
     */
    JsonVO<BatchOperateResultVO> deleteBatch(VerificationBatchDeleteDTO dto);

    /**
     * 导入核销单数据
     * @param file 导入文件
     * @param query 导入查询参数
     * @return 导入结果
     */
    JsonVO<ImportResultVO> importData(MultipartFile file, VerificationImportQuery query);
}
