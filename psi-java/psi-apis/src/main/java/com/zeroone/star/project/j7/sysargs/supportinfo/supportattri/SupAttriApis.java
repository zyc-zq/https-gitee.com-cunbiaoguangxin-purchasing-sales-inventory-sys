package com.zeroone.star.project.j7.sysargs.supportinfo.supportattri;

import com.zeroone.star.project.dto.j7.sysargs.supportinfo.supportattri.AddAttributeDTO;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.supportattri.UpdateAttributeDTO;

/**
 * 类名：SupAttriApis
 * 包名：com.zeroone.star.project.j7.sysargs.supportinfo.supportattri
 * 描述：辅助属性接口
 * 作者：hh
 * 创建日期：2025/10/18
 * 版本号：V1.0
 */
public interface SupAttriApis {
    /**
     * 新增辅助属性
     * @param dto 新增参数
     * @return 是否成功（true=成功，false=失败）
     */
    boolean addAttribute(AddAttributeDTO dto);

    /**
     * 修改指定辅助属性
     * @param dto 修改参数（含ID）
     * @return 是否成功（true=成功，false=失败）
     */
    boolean updateAttribute(UpdateAttributeDTO dto);

    /**
     * 删除指定辅助属性
     * @param id 属性ID
     * @return 是否成功（true=成功，false=失败）
     */
    boolean deleteAttribute(String id);
}
