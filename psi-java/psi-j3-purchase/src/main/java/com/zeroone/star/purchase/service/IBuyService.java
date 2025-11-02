package com.zeroone.star.purchase.service;

import com.zeroone.star.project.dto.j3.purchase.PurchaseNoteGenerateDataDTO;
import com.zeroone.star.purchase.DO.BuyDO;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * <p>
 * 采购单 服务类
 * </p>
 *
 * @author 小夏
 * @since 2025-10-27
 */
public interface IBuyService extends IService<BuyDO> {
    /**
     * 生成采购单数据
     */
    PurchaseNoteGenerateDataDTO generatePurchaseData(List<String> ids);
}
