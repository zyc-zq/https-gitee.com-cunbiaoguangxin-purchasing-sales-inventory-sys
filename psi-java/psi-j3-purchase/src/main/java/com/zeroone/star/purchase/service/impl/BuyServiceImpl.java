package com.zeroone.star.purchase.service.impl;

import com.zeroone.star.purchase.DO.BuyDO;
import com.zeroone.star.purchase.mapper.BuyMapper;
import com.zeroone.star.purchase.service.IBuyService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 采购单 服务实现类
 * </p>
 *
 * @author 小夏
 * @since 2025-10-27
 */
@Service("purchaseIBuyService")
public class BuyServiceImpl extends ServiceImpl<BuyMapper, BuyDO> implements IBuyService {

}
