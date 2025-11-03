package com.zeroone.star.purchase.service;

import com.zeroone.star.project.dto.j3.purchase.CheckOutReturnGoodsDTO;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.purchase.DO.BreDO;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 采购退货单 服务类
 * </p>
 *
 * @author 小夏
 * @since 2025-10-27
 */
public interface IBreService extends IService<BreDO> {
    /**
     * 核对反核对接口
     */
    JsonVO<Integer> checkOut(CheckOutReturnGoodsDTO checkOutReturnGoodsDTO);
}
