package com.zeroone.star.project.j6.payment_order;

import com.zeroone.star.project.dto.j6.payment_order.IsOmyBillDTO;
import com.zeroone.star.project.vo.JsonVO;

import java.util.List;

public interface IsOmyBillApis {
    /**
     *新增账单表记录
     * @param addDto 新增数据
     * @return 新增结果
     */
    JsonVO<String> addIsOmyBill(IsOmyBillDTO addDto);

    /**
     * 修改账单表记录
     * @param dto 修改数据
     * @return 修改结果
     */
    JsonVO<String> modifyIsOmyBill(IsOmyBillDTO dto);


    /**
     *删除账单表记录
     * @param ids 要删除数据的编号
     * @return 删除结果
     */
    JsonVO<List<String>> removeIsOmyBill(List<String> ids);

}
