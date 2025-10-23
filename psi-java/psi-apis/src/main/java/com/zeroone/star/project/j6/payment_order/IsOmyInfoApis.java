package com.zeroone.star.project.j6.payment_order;

import com.zeroone.star.project.dto.j6.payment_order.IsOmyInfoDTO;
import com.zeroone.star.project.vo.JsonVO;

public interface IsOmyInfoApis {

    /**
     * 修改付款单(修改信息表记录)
     * @param dto 修改数据
     * @return 修改结果
     */
    JsonVO<String> modifyIsOmyInfo(IsOmyInfoDTO dto);


}
