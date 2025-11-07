package com.zeroone.star.purchase.service;

import com.zeroone.star.purchase.DO.BuyInfoDO;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * <p>
 * 采购单详情 服务类
 * </p>
 *
 * @author 小夏
 * @since 2025-10-27
 */
public interface IBuyInfoService extends IService<BuyInfoDO> {

    List<BuyInfoDO> selectBatchByPids (List<String> pids);
}
