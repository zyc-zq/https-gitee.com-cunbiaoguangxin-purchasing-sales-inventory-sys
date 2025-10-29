package com.zeroone.star.capital.service;

import com.zeroone.star.capital.DO.BillDO;
import com.baomidou.mybatisplus.extension.service.IService;
import com.zeroone.star.project.dto.j3.capital.VerificationSheetDTO;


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
}
