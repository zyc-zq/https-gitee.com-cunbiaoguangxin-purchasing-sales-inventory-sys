package com.zeroone.star.capital.mapper;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zeroone.star.capital.DO.BillDO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zeroone.star.project.dto.j3.capital.VerificationSheetBillWrittenDTO;
import com.zeroone.star.project.dto.j3.purchase.PurchaseReturnDetailReportDTO;
import com.zeroone.star.project.dto.j3.capital.VerificationSheetPendingBillOffDTO;
import com.zeroone.star.project.query.j3.capital.VerificationBillWrittenQuery;
import com.zeroone.star.project.query.j3.capital.VerificationPendingBillQuery;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 核销单 Mapper 接口
 * </p>
 *
 * @author 小夏
 * @since 2025-10-27
 */
@Mapper
public interface BillMapper extends BaseMapper<BillDO> {


    Page<VerificationSheetPendingBillOffDTO> listPendingWriteOff00(
            Page<VerificationSheetPendingBillOffDTO> page,
            @Param("query") VerificationPendingBillQuery query);

    Page<VerificationSheetPendingBillOffDTO> listPendingWriteOff01(
            Page<VerificationSheetPendingBillOffDTO> page,
            @Param("query")VerificationPendingBillQuery query);

    Page<VerificationSheetPendingBillOffDTO> listPendingWriteOff02(
            Page<VerificationSheetPendingBillOffDTO> page,
            @Param("query")VerificationPendingBillQuery query);

    Page<VerificationSheetPendingBillOffDTO> listPendingWriteOff03(
            Page<VerificationSheetPendingBillOffDTO> page,
            @Param("query")VerificationPendingBillQuery query);

    Page<VerificationSheetBillWrittenDTO> listWrittenOff(
            Page<VerificationSheetBillWrittenDTO> page,
            @Param("query") VerificationBillWrittenQuery query);
}
