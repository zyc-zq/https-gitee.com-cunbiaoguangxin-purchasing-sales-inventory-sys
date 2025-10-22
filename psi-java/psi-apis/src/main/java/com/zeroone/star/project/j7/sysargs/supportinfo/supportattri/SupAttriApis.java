package com.zeroone.star.project.j7.sysargs.supportinfo.supportattri;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.supportattri.SupportAttriAddDTO;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.supportattri.SupportAttriDTO;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.supportattri.SupportAttriDetailDTO;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.supportattri.UpdateAttriDTO;
import com.zeroone.star.project.query.j7.sysargs.supportinfo.supportattri.SupportAttriQuery;
import com.zeroone.star.project.vo.JsonVO; * 包名：com.zeroone.star.project.j7.sysargs.supportinfo.supportattri
 * 描述：辅助属性接口
 * 作者：昭熙
 * 创建日期：2025/10/18
 * 版本号：V1.0
 */
public interface SupAttriApis{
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
    JsonVO<String> updateSupportAttri(UpdateAttriDTO updateAttriDTO);
/*
     * 获取辅助属性列表
     */
    JsonVO<PageDTO<SupportAttriDTO>> querySupportAttri(SupportAttriQuery query);    /*
     * 获取指定属性详情
     */
    JsonVO<SupportAttriDetailDTO> querySupportAttriDetail(String id);

    /*
     * 获取属性名与属性内容列表
     */
    JsonVO<PageDTO<SupportAttriDetailDTO>> querySupportAttriList();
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

    /**
     * 获取辅助属性列表
     */
    JsonVO<PageDTO<SupportAttriDTO>> querySupportAttri(SupportAttriQuery query);
    /**
     * 获取指定属性详情
     */
    JsonVO<SupportAttriDetailDTO> querySupportAttriDetail(String id);
    /**
     * 获取属性名与属性内容列表
     */
    JsonVO<PageDTO<SupportAttriDetailDTO>> querySupportAttriList();
}
