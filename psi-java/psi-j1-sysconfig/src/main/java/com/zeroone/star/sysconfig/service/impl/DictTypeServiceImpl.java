package com.zeroone.star.sysconfig.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.alibaba.spring.util.BeanUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j1.sysconfig.DictTypeDTO;
import com.zeroone.star.project.query.j1.sysconfig.DictTypeNameQuery;
import com.zeroone.star.project.query.j1.sysconfig.DictTypeQury;
import com.zeroone.star.sysconfig.entity.Dict;
import com.zeroone.star.sysconfig.entity.DictType;
import com.zeroone.star.sysconfig.mapper.DictMapper;
import com.zeroone.star.sysconfig.mapper.DictTypeMapper;
import com.zeroone.star.sysconfig.service.IDictTypeService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * <p>
 * 字典类型 服务实现类
 * </p>
 *
 * @author heavydrink
 * @since 2025-10-22
 */
@Service
public class DictTypeServiceImpl extends ServiceImpl<DictTypeMapper, DictType> implements IDictTypeService {
    @Resource
    DictMapper dictMapper;
    @Autowired
    private DictTypeMapper dictTypeMapper;

    @Override
    public PageDTO<DictTypeDTO> getDictTypeList(DictTypeQury dictTypeQury) {
        Page<DictType> page = Page.of(dictTypeQury.getPageIndex(), dictTypeQury.getPageSize());
        Page<DictType> result = this.lambdaQuery()
                .like(dictTypeQury.getName() != null, DictType::getName, dictTypeQury.getName())
                .like(dictTypeQury.getId() != null, DictType::getId, dictTypeQury.getId())
                .like(dictTypeQury.getCode() != null, DictType::getCode, dictTypeQury.getCode())
                .like(dictTypeQury.getRemark() != null, DictType::getRemark, dictTypeQury.getRemark())
                .page(page);

        return PageDTO.create(result, dictType->{
            DictTypeDTO dto = new DictTypeDTO();
            BeanUtil.copyProperties(dictType, dto);
            return dto;

        });
    }


    @Override
    public List<DictTypeNameQuery> getDictTypeNameList() {
     List<DictType> list= dictTypeMapper.selectList(null);
     if(list==null){return new ArrayList<>();}
     List<DictTypeNameQuery> l=new ArrayList<>();
     for(DictType dd:list){
         DictTypeNameQuery d=new DictTypeNameQuery();
         d.setName(dd.getName());
         d.setId(dd.getId());
         l.add(d);
     }
        return l;
    }


}
