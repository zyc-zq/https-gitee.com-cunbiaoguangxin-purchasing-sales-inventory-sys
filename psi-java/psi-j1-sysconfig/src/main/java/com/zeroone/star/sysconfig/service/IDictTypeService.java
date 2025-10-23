package com.zeroone.star.sysconfig.service;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j1.sysconfig.DictTypeDTO;
import com.zeroone.star.project.query.j1.sysconfig.DictTypeNameQuery;
import com.zeroone.star.project.query.j1.sysconfig.DictTypeQury;
import com.zeroone.star.sysconfig.entity.DictType;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * <p>
 * 字典类型 服务类
 * </p>
 *
 * @author heavydrink
 * @since 2025-10-22
 */
public interface IDictTypeService extends IService<DictType> {

    PageDTO<DictTypeDTO> getDictTypeList(DictTypeQury dictTypeQury);


    List<DictTypeNameQuery> getDictTypeNameList();
}
