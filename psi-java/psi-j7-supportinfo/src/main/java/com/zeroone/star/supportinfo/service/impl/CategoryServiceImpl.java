package com.zeroone.star.supportinfo.service.impl;

import com.zeroone.star.supportinfo.mapper.CategoryMapper;
import com.zeroone.star.supportinfo.service.CategoryService;
import com.zeroone.star.supportinfo.entity.Category;
import com.zeroone.star.project.query.j7.sysargs.supportinfo.goodscategory.CategoryAddQuery;
import com.zeroone.star.project.query.j7.sysargs.supportinfo.goodscategory.CategoryUpdateQuery;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CategoryServiceImpl implements CategoryService {
    @Autowired
    CategoryMapper categoryMapper;
    @Override
    public boolean updateCategory(CategoryUpdateQuery query) {
        Category category=new Category();
        BeanUtils.copyProperties(query,category);
        return categoryMapper.updateById(category)>0;
    }
    @Override
    public boolean insertCategory(CategoryAddQuery query) {
        Category category=new Category();
        BeanUtils.copyProperties(query,category);
        return categoryMapper.insert(category)>0;
    }

    @Override
    public boolean deleteCategory(Integer id) {
        return categoryMapper.deleteById(id)>0;
    }
}
