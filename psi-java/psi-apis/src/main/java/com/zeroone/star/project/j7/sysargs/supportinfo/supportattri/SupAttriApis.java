package com.zeroone.star.project.j7.sysargs.supportinfo.supportattri;

import com.zeroone.star.project.dto.j7.sysargs.supportinfo.supportattri.sysargs.SupportAttriAddDTO;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.supportattri.sysargs.SupportAttriDetailDTO;
import com.zeroone.star.project.vo.JsonVO;

/**
 * 类名：SupAttriApis
 * 包名：com.zeroone.star.project.j7.sysargs.supportinfo.supportattri
 * 描述：辅助属性接口
 * 作者：昭熙
 * 创建日期：2025/10/18
 * 版本号：V1.0
 */
public interface SupAttriApis {
    /**
     * 增加辅助属性
     *
     * @Param 增加辅助属性数据对象
     *
     *
     * */
    JsonVO<String> addSupportAttri(SupportAttriAddDTO supportAttriAddDTO);

    /**
     * 删除辅助属性
     *
     * @Param 辅助属性ID
     *
     * */
    JsonVO<String> deleteSupportAttri(String id);

    /**
     * 修改辅助属性
     *
     * @Param 详细辅助属性数据对象
     *
     * */
    JsonVO<String> updateSupportAttri(SupportAttriDetailDTO supportAttriDetailDTO);

}
