package com.zeroone.star.capital.service;

import com.zeroone.star.capital.DO.BillDO;
import com.baomidou.mybatisplus.extension.service.IService;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j3.capital.VerificationSheetBillWrittenDTO;
import com.zeroone.star.project.dto.j3.capital.VerificationSheetPendingBillOffDTO;
import com.zeroone.star.project.query.j3.capital.VerificationBillWrittenQuery;
import com.zeroone.star.project.query.j3.capital.VerificationPendingBillQuery;
import com.zeroone.star.project.vo.JsonVO;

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
     * 获取需要核销的单据列表
     *
     * @param query 查询参数
     * @return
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



}
