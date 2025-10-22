package com.zeroone.star.project.j3.capital;



import com.zeroone.star.project.dto.j3.capital.VerificationAuditDTO;
import com.zeroone.star.project.dto.j3.capital.VerificationBatchDeleteDTO;
import com.zeroone.star.project.query.j3.capital.VerificationImportQuery;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.project.vo.j3.capital.BatchOperateResultVO;
import com.zeroone.star.project.vo.j3.capital.ImportResultVO;
import org.springframework.web.multipart.MultipartFile;
import com.zeroone.star.project.dto.j3.capital.VerificationSheetAddDTO;
import com.zeroone.star.project.dto.j3.capital.VerificationSheetDTO;
import com.zeroone.star.project.dto.j3.capital.VerificationSheetModifyDTO;
import com.zeroone.star.project.vo.j3.capital.VerificationSheetAddVO;
import com.zeroone.star.project.vo.j3.capital.VerificationSheetModifyVO;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j3.capital.VerificationSheetBillWrittenDTO;
import com.zeroone.star.project.dto.j3.capital.VerificationSheetPendingBillOffDTO;
import com.zeroone.star.project.query.j3.capital.VerificationPendingBillQuery;
import com.zeroone.star.project.query.j3.capital.VerificationBillWrittenQuery;

import org.springframework.http.ResponseEntity;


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

    /**
     * 获取指定核销单详情
     * @param id
     * @return JsonVO<VerificationSheetDTO>
     */
    public JsonVO<VerificationSheetDTO> getVerificationSheetDetail(String id);

    /**
     * 新增核销单
     * @param verificationSheetAddDTO
     * @return JsonVO<VerificationSheetAddVO>
     */
    public JsonVO<VerificationSheetAddVO> addVerificationSheet(VerificationSheetAddDTO verificationSheetAddDTO);

    /**
     * 修改核销单
     * @param verificationSheetModifyDTO
     * @return JsonVO<VeritificationSheetAddVO>
     */
    public JsonVO<VerificationSheetModifyVO> updateVerificationSheet(VerificationSheetModifyDTO verificationSheetModifyDTO);

    /**
     * 获取待核销单列表
     *
     * @param query 查询参数
     * @return 待核销单列表
     * @author: 简单点
     * @date: 2025/10/19
     */
    JsonVO<PageDTO<VerificationSheetPendingBillOffDTO>> listPendingWriteOff(VerificationPendingBillQuery query);

    /**
     * 获取核销单列表
     *
     * @param query 查询参数
     * @return 核销单列表
     * @author: 简单点
     * @date: 2025/10/19
     */
    JsonVO<PageDTO<VerificationSheetBillWrittenDTO>> listWrittenOff(VerificationBillWrittenQuery query);



    /**
     * 获取核销单报表
     *
     * @param query 待核销单查询参数
     * @return 核销单报表
     * @author: 简单点
     * @date: 2025/10/19
     */
    ResponseEntity<byte[]> listWrittenOffReport(VerificationBillWrittenQuery query);
}
