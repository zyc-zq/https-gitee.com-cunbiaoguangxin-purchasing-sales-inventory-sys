package com.zeroone.star.purchase.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j3.purchase.PurchaseReturnAddDTO;
import com.zeroone.star.project.query.j3.purchase.PurchaseReturnQuery;
import com.zeroone.star.project.vo.j3.purchase.PurchaseReturnDetailVO;
import com.zeroone.star.project.vo.j3.purchase.PurchaseReturnListVO;
import com.zeroone.star.purchase.DO.BreDO;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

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
     * @author xiaoliu
     * 获取获取采购退货单列表VO并封装为PageDTO
     * @param purchaseReturnQuery
     * @return
     */
    PageDTO<PurchaseReturnListVO> getPurchaseReturnPageDATO(PurchaseReturnQuery purchaseReturnQuery);


    /**
     * @author xiaoliu
     * 新增采购退货单
     * @param purchaseReturnAddDTO
     * @return
     */
    String addPurchaseReturn(PurchaseReturnAddDTO purchaseReturnAddDTO);


}

