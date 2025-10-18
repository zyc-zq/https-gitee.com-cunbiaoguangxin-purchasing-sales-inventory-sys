package com.zeroone.star.project.j1.sysconfig;

import com.zeroone.star.project.dto.j1.sysconfig.DictDTO;
import com.zeroone.star.project.dto.j1.sysconfig.DictNamesDTO;
import com.zeroone.star.project.query.j1.sysconfig.DictQuery;
import com.zeroone.star.project.vo.JsonVO;

import java.util.List;

/**
 * <p>
 * 描述：字典管理
 * </p>
 * @author fish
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
}
