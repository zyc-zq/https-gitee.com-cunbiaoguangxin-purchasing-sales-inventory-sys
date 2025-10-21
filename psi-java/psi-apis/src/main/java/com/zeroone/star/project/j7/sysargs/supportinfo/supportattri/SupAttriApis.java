package com.zeroone.star.project.j7.sysargs.supportinfo.supportattri;

/** 
 * 类名：SupAttriApis
 * 包名：com.zeroone.star.project.j7.sysargs.supportinfo.supportattri
 * 描述：辅助属性接口
 * 作者：昭熙
 * 创建日期：2025/10/18
 * 版本号：V1.0
 */
public interface SupAttriApis {    /**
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
    JsonVO<String> updateSupportAttri(SupportAttriDetailDTO supportAttriDetailDTO);    /*
     * 获取辅助属性列表
     */
    JsonVO<PageDTO<SupportAttriDTO>> querySupportAttri(SupportAttriQuery query);

    /*
     * 获取指定属性详情
     */
    JsonVO<SupportAttriDetailDTO> querySupportAttriDetail(String id);

    /*
     * 获取属性名与属性内容列表
     */
    JsonVO<PageDTO<SupportAttriDetailDTO>> querySupportAttriList();
}
