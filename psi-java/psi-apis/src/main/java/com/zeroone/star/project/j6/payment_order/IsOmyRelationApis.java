package com.zeroone.star.project.j6.payment_order;

import com.zeroone.star.project.dto.j6.payment_order.IsOmyFullDetailDTO;
import com.zeroone.star.project.vo.JsonVO;

public interface IsOmyRelationApis {

    /**
     * 获取完整详情（主表+信息+账单）
     * @param id 主表ID
     * @return 查询结果
     */
     JsonVO<IsOmyFullDetailDTO> queryFullDetail(String id);

}
