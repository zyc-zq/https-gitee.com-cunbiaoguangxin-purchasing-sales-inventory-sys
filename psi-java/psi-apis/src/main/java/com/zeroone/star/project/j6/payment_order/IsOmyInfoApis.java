package com.zeroone.star.project.j6.payment_order;

import com.zeroone.star.project.dto.j6.payment_order.IsOmyInfoDTO;
import com.zeroone.star.project.vo.JsonVO;

import java.util.List;

public interface IsOmyInfoApis {
    /**
     *新增信息表记录
     * @param addDto 新增数据
     * @return 新增结果
     */
    JsonVO<String> addIsOmyInfo(IsOmyInfoDTO addDto);

    /**
     * 修改信息表记录
     * @param dto 修改数据
     * @return 修改结果
     */
    JsonVO<String> modifyIsOmyInfo(IsOmyInfoDTO dto);


    /**
     *删除信息表记录
     * @param ids 要删除数据的编号
     * @return 删除结果
     */
    JsonVO<List<String>> removeIsOmyInfo(List<String> ids);
}
