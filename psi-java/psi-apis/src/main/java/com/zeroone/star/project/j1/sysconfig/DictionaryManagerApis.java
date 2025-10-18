package com.zeroone.star.project.j1.sysconfig;

import com.zeroone.star.project.dto.j1.sysconfig.DictTypeDTO;
import com.zeroone.star.project.dto.j1.sysconfig.DictTypeDeleteDTO;
import com.zeroone.star.project.dto.j1.sysconfig.DictTypeUpdateDTO;
import com.zeroone.star.project.vo.JsonVO;

/**
 * <p>
 * 描述：字典管理
 * </p>
 *
 * @author heavydrink
 * @version 1.0.0
 */
public interface DictionaryManagerApis {
    /**
     * 新增字典类型
     * 创建一个新的字典类型，用于管理系统中的字典分类
     * @param dictTypeDTO 字典类型数据
     * @return 新增结果
     * @author Allure1
     */
    JsonVO<String> addDictType(DictTypeDTO dictTypeDTO);

    /**
     * 修改字典类型
     * 根据ID修改字典类型的名称和备注信息（编码不可修改）
     * @param updateDTO 字典类型修改数据
     * @return 修改结果
     * @author Allure1
     */
    JsonVO<String> updateDictType(DictTypeUpdateDTO updateDTO);

    /**
     * 删除字典类型
     * 根据ID删除字典类型，如果存在关联字典项需要先处理关联数据
     * @param deleteDTO 字典类型删除数据
     * @return 删除结果
     * @author Allure1
     */
    JsonVO<String> deleteDictType(DictTypeDeleteDTO deleteDTO);
}
