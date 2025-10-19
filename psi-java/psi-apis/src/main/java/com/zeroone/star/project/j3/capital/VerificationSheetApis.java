package com.zeroone.star.project.j3.capital;

import com.zeroone.star.project.dto.j3.capital.VeritificationSheetAddDTO;
import com.zeroone.star.project.dto.j3.capital.VeritificationSheetDTO;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.project.vo.j3.capital.VeritificationSheetAddVO;
import com.zeroone.star.project.vo.j3.capital.VeritificationSheetModifyVO;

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
     * @return JsonVO<VeritificationSheetDTO>
     */
    public JsonVO<VeritificationSheetDTO> getVerificationSheetDetail(String id);

    /**
     * 新增核销单
     * @param verificationSheetAddDTO
     * @return JsonVO<VeritificationSheetAddVO>
     */
    public JsonVO<VeritificationSheetAddVO> addVerificationSheet(VeritificationSheetAddDTO verificationSheetAddDTO);

    /**
     * 修改核销单
     * @param verificationSheetAddDTO
     * @return JsonVO<VeritificationSheetAddVO>
     */
    public JsonVO<VeritificationSheetModifyVO> updateVerificationSheet(VeritificationSheetAddDTO verificationSheetAddDTO);
}
