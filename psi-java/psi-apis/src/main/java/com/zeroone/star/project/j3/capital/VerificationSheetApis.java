package com.zeroone.star.project.j3.capital;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j3.capital.VerificationSheetBillWrittenDTO;
import com.zeroone.star.project.dto.j3.capital.VerificationSheetPendingBillOffDTO;
import com.zeroone.star.project.query.j3.capital.PendingBillQuery;
import com.zeroone.star.project.query.j3.capital.BillWrittenQuery;
import com.zeroone.star.project.vo.JsonVO;
import org.springframework.http.ResponseEntity;

/**
 * @Author: 小夏
 * @CreateTime: 2025-10-18
 * @Description: 资金管理-核销单相关接口定义
 * @Version: 1.0
 */
public interface VerificationSheetApis {
    /**
     * 获取待核销单列表
     *
     * @param query 查询参数
     * @return 待核销单列表
     * @author: 简单点
     * @date: 2025/10/19
     */
    JsonVO<PageDTO<VerificationSheetPendingBillOffDTO>> listPendingWriteOff(PendingBillQuery query);

    /**
     * 获取核销单列表
     *
     * @param query 查询参数
     * @return 核销单列表
     * @author: 简单点
     * @date: 2025/10/19
     */
    JsonVO<PageDTO<VerificationSheetBillWrittenDTO>> listWrittenOff(BillWrittenQuery query);



    /**
     * 获取核销单报表
     *
     * @param query 待核销单查询参数
     * @return 核销单报表
     * @author: 简单点
     * @date: 2025/10/19
     */
    ResponseEntity<byte[]> listWrittenOffReport(BillWrittenQuery query);
}
