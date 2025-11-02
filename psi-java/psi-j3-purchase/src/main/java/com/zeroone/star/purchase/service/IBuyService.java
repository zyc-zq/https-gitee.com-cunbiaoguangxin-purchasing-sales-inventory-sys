package com.zeroone.star.purchase.service;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j3.purchase.PurchaseNoteListDTO;
import com.zeroone.star.project.query.j3.purchase.PurchaseNoteQuery;
import com.zeroone.star.purchase.DO.BuyDO;
import com.baomidou.mybatisplus.extension.service.IService;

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
     * 根据条件分页查询采购单列表
     * @param query 查询条件
     * @return 采购单列表分页数据
     * @author 加减法
     */
    PageDTO<PurchaseNoteListDTO> listPurchaseNote(PurchaseNoteQuery query);
}
