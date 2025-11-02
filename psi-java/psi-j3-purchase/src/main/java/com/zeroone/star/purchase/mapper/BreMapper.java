package com.zeroone.star.purchase.mapper;

import com.zeroone.star.project.dto.j3.purchase.PurchaseReturnDetailReportDTO;
import com.zeroone.star.purchase.DO.BreDO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * <p>
 * 采购退货单 Mapper 接口
 * </p>
 *
 * @author 小夏
 * @since 2025-10-27
 */
@Mapper
public interface BreMapper extends BaseMapper<BreDO> {

    List<PurchaseReturnDetailReportDTO> exportBreInfo(List<String> ids);
}
