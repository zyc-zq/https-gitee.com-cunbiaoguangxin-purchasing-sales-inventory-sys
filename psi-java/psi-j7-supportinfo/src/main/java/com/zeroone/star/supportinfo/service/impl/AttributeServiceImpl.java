package com.zeroone.star.supportinfo.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.supportattri.AttributeDTO;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.supportattri.AttributeDetailDTO;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.supportattri.AttributeInfoDTO;
import com.zeroone.star.project.query.PageQuery;
import com.zeroone.star.project.query.j7.sysargs.supportinfo.supportattri.AttributeQuery;
import com.zeroone.star.supportinfo.entity.Attribute;
import com.zeroone.star.supportinfo.entity.AttributeInfo;
import com.zeroone.star.supportinfo.mapper.AttributeMapper;
import com.zeroone.star.supportinfo.service.IAttributeService;
import org.apache.commons.lang.StringUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 辅助属性[基础] 服务实现类
 * </p>
 *
 * @author hh
 * @since 2025-10-24
 */
@Service
public class AttributeServiceImpl extends ServiceImpl<AttributeMapper, Attribute> implements IAttributeService {

    @Resource
    MsAttributeMapper ms;

    @Override
    public PageDTO<AttributeDTO> listSupportAttri(AttributeQuery query) {
        // 构建分页查询对象
        Page<Attribute> page = new Page<>(query.getPageIndex(), query.getPageSize());
        // 构建查询条件对象
        QueryWrapper<Attribute> queryWrapper = new QueryWrapper<>();
        queryWrapper.like(!StringUtils.isEmpty(query.getName()), "name", query.getName());
        queryWrapper.like(!StringUtils.isEmpty(query.getData()), "data", query.getData());
        queryWrapper.orderBy(true, true, "sort");
        Page<Attribute> pageRes = baseMapper.selectPage(page, queryWrapper);
        return PageDTO.create(pageRes, ms::attributeToAttributeDTO);
    }

    @Override
    public AttributeDetailDTO getSupportAttriDetail(String id) {
        // 获取查询的辅助属性对象
        Attribute attribute = baseMapper.selectById(id);
        if (attribute == null) {
            return null;
        }
        // 获取属性内容对象同时转为DTO
        List<AttributeInfoDTO> contentDTOs = baseMapper.selectContentByPid(attribute.getId()).stream()
                .map(content -> new AttributeInfoDTO(content.getId(), content.getName()))
                .collect(Collectors.toList());
        AttributeDetailDTO attributeDetailDTO = new AttributeDetailDTO();
        attributeDetailDTO.setId(attribute.getId());
        attributeDetailDTO.setName(attribute.getName());
        attributeDetailDTO.setSort(attribute.getSort());
        attributeDetailDTO.setData(attribute.getData());
        attributeDetailDTO.setContent(contentDTOs);
        return attributeDetailDTO;
    }

    @Override
    public PageDTO<AttributeDetailDTO> listSupportAttriList(PageQuery query) {
        // 创建分页对象
        Page<Attribute> page = new Page<>(query.getPageIndex(), query.getPageSize());
        // 构建查询条件对象
        QueryWrapper<Attribute> queryWrapper = new QueryWrapper<>();
        // 执行分页查询
        Page<Attribute> pageAttrs = baseMapper.selectPage(page, queryWrapper);

        // 转换为DTO
        List<AttributeDetailDTO> details = pageAttrs.getRecords().stream()
                .map(attr -> {
                    AttributeDetailDTO dto = new AttributeDetailDTO();
                    dto.setId(attr.getId());
                    dto.setName(attr.getName());
                    dto.setSort(attr.getSort());
                    dto.setData(attr.getData());
                    // 查询当前属性的所有子属性内容
                    List<AttributeInfo> contents = baseMapper.selectContentByPid(attr.getId());
                    List<AttributeInfoDTO> contentDTOs = contents.stream()
                            .map(content -> new AttributeInfoDTO(content.getId(), content.getName()))
                            .collect(Collectors.toList());
                    dto.setContent(contentDTOs);
                    return dto;
                })
                .collect(Collectors.toList());

        // 创建Page对象
        Page<AttributeDetailDTO> pageRes = new Page<>(query.getPageIndex(), query.getPageSize());
        pageRes.setTotal(pageAttrs.getTotal());
        pageRes.setRecords(details);

        return PageDTO.create(pageRes);
    }
}
