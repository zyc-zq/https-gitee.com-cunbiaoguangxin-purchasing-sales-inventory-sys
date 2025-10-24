package com.zeroone.star.fund.service;

import com.zeroone.star.fund.entity.ImyInfo;
import com.baomidou.mybatisplus.extension.service.IService;
import com.zeroone.star.project.dto.j4.fund.FundReceiptDetailDTO;
import com.zeroone.star.project.vo.JsonVO;

import javax.validation.constraints.NotNull;

/**
 * <p>
 * 收款单详情 服务类
 * </p>
 *
 * @author icefast
 * @since 2025-10-24
 */
public interface IImyInfoService extends IService<ImyInfo> {

    JsonVO<FundReceiptDetailDTO> selectFundReceiptDetail(@NotNull String id);
}
