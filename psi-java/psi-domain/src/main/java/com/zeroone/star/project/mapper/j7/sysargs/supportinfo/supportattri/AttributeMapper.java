package com.zeroone.star.project.mapper.j7.sysargs.supportinfo.supportattri;

import com.zeroone.star.project.entity.j7.sysargs.supportinfo.Attribute;

/**
*来自昭熙的说明
*@author 昭熙
*@data 2025/10/21
*/

public interface AttributeMapper {
    /**
     * 新增辅助属性
     * @param attribute 辅助属性实体
     * @return 影响行数（1=成功，0=失败）
     */
    int insert(Attribute attribute);

    /**
     * 根据ID修改辅助属性
     * @param attribute 辅助属性实体（含ID和修改字段）
     * @return 影响行数（1=成功，0=失败）
     */
    int updateById(Attribute attribute);

    /**
     * 根据ID删除辅助属性
     * @param id 属性ID
     * @return 影响行数（1=成功，0=失败）
     */
    int deleteById(String id);
}
