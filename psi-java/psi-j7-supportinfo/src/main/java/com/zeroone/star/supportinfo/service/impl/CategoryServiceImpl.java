package com.zeroone.star.supportinfo.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zeroone.star.supportinfo.mapper.CategoryMapper;
import com.zeroone.star.supportinfo.service.CategoryService;
import com.zeroone.star.supportinfo.entity.Category;
import com.zeroone.star.project.query.j7.sysargs.supportinfo.goodscategory.CategoryAddQuery;
import com.zeroone.star.project.query.j7.sysargs.supportinfo.goodscategory.CategoryUpdateQuery;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CategoryServiceImpl extends ServiceImpl<CategoryMapper,Category> implements CategoryService {
    @Override
    public boolean updateCategory(CategoryUpdateQuery query) {
        Category category = new Category();
        BeanUtils.copyProperties(query, category);

        return this.updateById(category);
    }

    @Override
    public boolean insertCategory(CategoryAddQuery query) {
        Category category = new Category();
        BeanUtils.copyProperties(query, category);
        return this.save(category);
    }

    @Override
    public boolean deleteCategory(Integer id) {
        return this.removeById(id);
    }
}
