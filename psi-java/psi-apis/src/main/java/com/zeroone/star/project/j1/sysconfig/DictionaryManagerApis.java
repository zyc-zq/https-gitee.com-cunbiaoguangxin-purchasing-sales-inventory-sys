package com.zeroone.star.project.j1.sysconfig;

import com.zeroone.star.project.dto.j1.sysconfig.DictDTO;
import com.zeroone.star.project.query.j1.sysconfig.DictQuery;
import com.zeroone.star.project.vo.JsonVO;

import java.util.List;

/**
 * <p>
 * 描述：字典管理
 * </p>
 *
 * @author fish,
 * @version 1.0.0
 */
public interface DictionaryManagerApis {

    /**
     * 获取字典名称列表
     *
     * @return 查询结果
     */
    public JsonVO<List<String>> getDictNameList(/*参数为字典类型*/);

    /**
     * 获取字典列表(条件+分页)
     * @param condition 查询条件
     * @return 查询结果
     */
    public JsonVO<DictDTO> queryList(DictQuery condition);
}
