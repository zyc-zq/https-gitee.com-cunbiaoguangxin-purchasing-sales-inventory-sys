package com.zeroone.star.project.j4;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j4.fund.FundReceiptDetailDTO;
import com.zeroone.star.project.dto.j4.fund.FundReceiptListDTO;
import com.zeroone.star.project.query.j4.fund.FundReceiptListQuery;
import com.zeroone.star.project.vo.JsonVO;

/**
 * <p>
 * 描述：资金管理-收款单接口
 * </p>
 * <p>版权：&copy;01星球</p>
 * <p>地址：01星球总部</p>
 * @author 阿伟学长
 * @version 1.0.0
 */
public interface FundReceiptFormApis {
    /**
     * 获取收款单列表
     * @param query
     * @return
     */
    JsonVO<PageDTO<FundReceiptListDTO>> fundReceiptList(FundReceiptListQuery query);

    /**
     * 获取收款单详情
     * @param id
     * @return
     */
    JsonVO<FundReceiptDetailDTO> fundReceiptDetail(String id);
}
