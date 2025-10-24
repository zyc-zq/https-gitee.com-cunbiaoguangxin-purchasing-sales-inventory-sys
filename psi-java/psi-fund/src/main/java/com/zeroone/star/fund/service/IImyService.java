package com.zeroone.star.fund.service;

import com.zeroone.star.fund.entity.Imy;
import com.baomidou.mybatisplus.extension.service.IService;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j4.fund.FundReceiptListDTO;
import com.zeroone.star.project.query.j4.fund.FundReceiptListQuery;
import com.zeroone.star.project.vo.JsonVO;

/**
 * <p>
 * 收款单 服务类
 * </p>
 *
 * @author icefast
 * @since 2025-10-24
 */
public interface IImyService extends IService<Imy> {

    /**
     * 查询收款单列表（条件 + 分页）
     * @return
     */
    JsonVO<PageDTO<FundReceiptListDTO>> pageList(FundReceiptListQuery query);
}
