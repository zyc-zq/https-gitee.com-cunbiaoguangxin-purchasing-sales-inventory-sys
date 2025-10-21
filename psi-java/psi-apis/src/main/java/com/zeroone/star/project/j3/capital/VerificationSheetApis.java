package com.zeroone.star.project.j3.capital;

import com.zeroone.star.project.dto.j3.capital.VerificationSheetAddDTO;
import com.zeroone.star.project.dto.j3.capital.VerificationSheetDTO;
import com.zeroone.star.project.dto.j3.capital.VerificationSheetModifyDTO;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.project.vo.j3.capital.VerificationSheetAddVO;
import com.zeroone.star.project.vo.j3.capital.VerificationSheetModifyVO;

/**
 * @Author: a
 * @CreateTime: 2025-10-18
 * @Description: 资金管理-核销单相关接口定义
 * @Version: 1.0
 */
public interface VerificationSheetApis {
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
}
