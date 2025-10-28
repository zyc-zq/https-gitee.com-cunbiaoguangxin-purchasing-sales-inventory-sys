package com.zeroone.star.capital.service;

import com.zeroone.star.capital.DO.BillDO;
import com.baomidou.mybatisplus.extension.service.IService;
import com.zeroone.star.project.dto.j3.capital.VerificationAuditDTO;
import com.zeroone.star.project.dto.j3.capital.VerificationBatchDeleteDTO;
import com.zeroone.star.project.query.j3.capital.VerificationImportQuery;
import com.zeroone.star.project.vo.j3.capital.BatchOperateResultVO;
import com.zeroone.star.project.vo.j3.capital.ImportResultVO;
import org.springframework.web.multipart.MultipartFile;

/**
 * <p>
 * 核销单 服务类
 * </p>
 *
 * @author 小夏
 * @since 2025-10-27
 */
public interface IBillService extends IService<BillDO> {

    /**
     * 批量审核与反审核核销单
     * @param dto 审核参数
     * @author 俊杰
     * @param isApprove true:审核 false:反审核
     * @return 批量操作结果
     */
    BatchOperateResultVO batchApprove(VerificationAuditDTO dto, boolean isApprove);

    /**
     * 批量删除核销单
     * @param dto 批量删除参数
     * @author 俊杰
     * @return 批量操作结果
     */
    BatchOperateResultVO batchDelete(VerificationBatchDeleteDTO dto);

    /**
     * 导入核销单数据
     * @param file 上传的Excel文件
     * @author 俊杰
     * @param query 导入查询参数
     * @return 导入结果
     */
    ImportResultVO importData(MultipartFile file, VerificationImportQuery query);
}
