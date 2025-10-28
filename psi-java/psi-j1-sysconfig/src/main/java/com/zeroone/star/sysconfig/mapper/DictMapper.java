package com.zeroone.star.sysconfig.mapper;


import com.zeroone.star.project.dto.PageDTO;

import com.zeroone.star.project.dto.j1.sysconfig.DictDTO;
import com.zeroone.star.project.query.j1.sysconfig.DictQuery;
import com.zeroone.star.sysconfig.entity.Dict;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.*;

import java.util.List;

import java.util.List;

/**
 * <p>
 * 字典 Mapper 接口
 * </p>
 *
 * @author heavydrink
 * @since 2025-10-22
 */
@Mapper
public interface DictMapper extends BaseMapper<Dict> {
    /**
     * 获取字典列表
     * */
    List<DictDTO> selectByCondition(DictQuery condition);

}
