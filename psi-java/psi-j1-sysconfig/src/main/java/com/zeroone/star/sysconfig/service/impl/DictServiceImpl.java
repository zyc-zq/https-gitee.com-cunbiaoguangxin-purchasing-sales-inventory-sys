package com.zeroone.star.sysconfig.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j1.sysconfig.DictDTO;
import com.zeroone.star.project.dto.j1.sysconfig.DictNamesDTO;
import com.zeroone.star.project.query.j1.sysconfig.DictQuery;
import com.zeroone.star.sysconfig.entity.Dict;
import com.zeroone.star.sysconfig.mapper.DictMapper;
import com.zeroone.star.sysconfig.service.IDictService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 字典 服务实现类
 * </p>
 *
 * @author heavydrink
 * @since 2025-10-22
 */
@Service
public class DictServiceImpl extends ServiceImpl<DictMapper, Dict> implements IDictService {
    @Resource
    MsDictMapper ms;


    public PageDTO<DictDTO> selectByCondition(DictQuery condition){
        Page<DictDTO> page = new Page<>(condition.getPageIndex(), condition.getPageSize());
        List<DictDTO> list = baseMapper.selectByCondition(condition);
        PageDTO<DictDTO> pageDTO = PageDTO.create(page);
        pageDTO.setRows(list);
        return pageDTO;
    }

    @Override
    public List<DictNamesDTO> selectByTid(String typeId) {
        QueryWrapper<Dict> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("tid", typeId);
        return  baseMapper.selectList(queryWrapper).stream()
                .map(ms::dictToDictNamesDto).collect(Collectors.toList());
    }
}
