package com.zeroone.star.project.j7.sysargs.supportinfo.supportattri.impl;

import com.zeroone.star.project.dto.j7.sysargs.supportinfo.supportattri.AddAttributeDTO;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.supportattri.UpdateAttributeDTO;
import com.zeroone.star.project.entity.j7.sysargs.supportinfo.Attribute;
import com.zeroone.star.project.j7.sysargs.supportinfo.supportattri.SupAttriApis;
import com.zeroone.star.project.mapper.j7.sysargs.supportinfo.supportattri.AttributeMapper;
import io.swagger.annotations.ApiModel;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

/**
 * 来自ailudick的说明
 * SupAttriApis实现类
 * @author 昭熙
 * @data 2025/10/21
 */

@Service
@ApiModel("辅助属性接口实现类")
public class SupAttriApisImpl implements SupAttriApis {

    @Autowired
    private AttributeMapper attributeMapper;
    @Override
    public boolean addAttribute(AddAttributeDTO dto) {
        Attribute attribute = new Attribute();
        attribute.setId(UUID.randomUUID().toString().replace("-", ""));
        return attributeMapper.insert(attribute) == 1;
    }

    @Override
    public boolean updateAttribute(UpdateAttributeDTO dto) {
        Attribute attribute = new Attribute();
        BeanUtils.copyProperties(dto, attribute);
        return attributeMapper.updateById(attribute) == 1;
    }

    @Override
    public boolean deleteAttribute(String id) {
        return attributeMapper.deleteById(id) == 1;
    }
    }

