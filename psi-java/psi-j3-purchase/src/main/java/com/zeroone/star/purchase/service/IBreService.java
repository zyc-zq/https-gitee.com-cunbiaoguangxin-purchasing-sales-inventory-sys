package com.zeroone.star.purchase.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.zeroone.star.project.query.j3.purchase.PurchaseReturnQuery;
import com.zeroone.star.project.vo.j3.purchase.PurchaseReturnDetailVO;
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
     * @param purchaseReturnQuery
     * @return
     * 获取查询包装类（用户根据哪些字段查询，根据前端用户传来的请求对象，得到 mybatis 框架支持的查询类）
     */
    //QueryWrapper<BreDO> getQueryWrapper(PurchaseReturnQuery purchaseReturnQuery);

    /**
     * @author xiaoliu
     * @param purchaseReturnQuery
     * @return
     * 获取BreDO列表
     */
    List<BreDO> getBreDOList(PurchaseReturnQuery purchaseReturnQuery);

    /**
     * @author xiaoliu
     * 获取采购退货单详情VO
     * @param id
     * @return
     */
    PurchaseReturnDetailVO getPurchaseReturnDetailVO(String id);
}

