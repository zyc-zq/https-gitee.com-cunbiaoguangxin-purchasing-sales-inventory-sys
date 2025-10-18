package com.zeroone.star.project.j1.sysconfig;

import com.zeroone.star.project.dto.j1.sysconfig.DictAddDTO;
import com.zeroone.star.project.dto.j1.sysconfig.DictDTO;
import com.zeroone.star.project.dto.j1.sysconfig.DictNamesDTO;
import com.zeroone.star.project.dto.j1.sysconfig.DictUpdateDTO;
import com.zeroone.star.project.query.j1.sysconfig.DictQuery;
import com.zeroone.star.project.vo.JsonVO;

import java.util.List;

/**
 * <p>
 * 描述：字典管理
 * </p>
 * @author fish、zhao0527
 * @version 1.0.0
 */
public interface DictionaryManagerApis {

    /**
     * 获取字典名称列表
     * @param type_name 字典类型名称
     * @return 查询结果
     */
    public JsonVO<List<DictNamesDTO>> getDictNameList(String type_name);

    /**
     * 获取字典列表(条件+分页)
     * @param condition 查询条件
     * @return 查询结果
     */
    public JsonVO<DictDTO> queryList(DictQuery condition);

    /**
     * 增加字典
     * @param dict 增加字典对象
     * @return 添加结果
     */
   JsonVO<String> addDict(DictAddDTO dict);

    /**
     * 修改字典
     * @param dict 修改字典对象
     * @return 修改结果
     */
    JsonVO<String> updateDict(DictUpdateDTO dict);

    /**
     * 删除字典
     * @param id 删除字典的id
     * @return 删除结果
     */
    JsonVO<String> deleteDict(String id);

}
