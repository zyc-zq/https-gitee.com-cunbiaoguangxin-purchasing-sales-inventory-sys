package com.zeroone.star.project.j6.payment_order;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j6.payment_order.*;
import com.zeroone.star.project.query.j6.payment_order.IsOmyQuery;
import com.zeroone.star.project.vo.JsonVO;

import java.util.List;

public interface IsOmyApis {
    /**
     * 新增主表记录和关联信息（自动审核）
     * @param addDto 新增数据
     * @return 新增结果
     */
    JsonVO<String> addIsOmyWithInfo(IsOmyWithInfoAddDTO addDto);

    /**
     * 修改主表记录
     * @param dto 修改数据
     * @return 修改结果
     */
    JsonVO<String> modifyIsOmy(IsOmyDTO dto);

    /**
     * 获取主表列表（包含账单表数据）
     * @param condition 查询条件
     * @return 查询结果
     */
    JsonVO<PageDTO<IsOmyWithInfoDTO>> queryAllWithBill(IsOmyQuery condition);

    /**
     * 获取单个主表详情（包含信息表数据）
     * @param id 编号
     * @return 查询结果
     */
    JsonVO<IsOmyWithInfoDTO> queryByIdWithInfo(String id);

    /**
     * 删除主表记录(同时删除bill表和info表)
     * @param ids 要删除数据的编号
     * @return 删除结果
     */
    JsonVO<List<String>> removeIsOmy(List<String> ids);

    /**
     * 切换审核状态（审核/反审核）
     * @param id 主表ID
     * @return 操作结果
     */
    JsonVO<String> toggleExamineStatus(String id);

}
