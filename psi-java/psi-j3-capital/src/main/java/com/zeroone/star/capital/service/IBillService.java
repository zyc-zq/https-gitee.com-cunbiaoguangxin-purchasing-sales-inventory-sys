package com.zeroone.star.capital.service;

import com.zeroone.star.capital.DO.BillDO;
import com.baomidou.mybatisplus.extension.service.IService;
import com.zeroone.star.project.dto.j3.capital.VerificationSheetAddDTO;
import com.zeroone.star.project.dto.j3.capital.VerificationSheetDTO;
import com.zeroone.star.project.dto.j3.capital.VerificationSheetModifyDTO;
import com.zeroone.star.project.vo.j3.capital.VerificationSheetAddVO;
import com.zeroone.star.project.vo.j3.capital.VerificationSheetModifyVO;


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
     * 获取核销单详情
     * @param id 核销单id
     * @return JsonVO<VerificationSheetDTO>
     * @author: a
     * @date: 2025/10/28
     */
    VerificationSheetDTO getVSDetailById(String id);

    /**
     * 新增核销单
     * @param verificationSheetAddDTO 添加核销单数据
     * @return JsonVO<VerificationSheetAddVO>
     * @author: a
     * @date: 2025/10/30
     */
    VerificationSheetAddVO addVS(VerificationSheetAddDTO verificationSheetAddDTO, String token);

    /**
     * 修改核销单
     * @param verificationSheetModifyDTO 修改核销单数据
     * @return JsonVO<VerificationSheetModifyVO>
     * @author: a
     * @date: 2025/10/30
     */
    VerificationSheetModifyVO updateVS(VerificationSheetModifyDTO verificationSheetModifyDTO, String token);
}
