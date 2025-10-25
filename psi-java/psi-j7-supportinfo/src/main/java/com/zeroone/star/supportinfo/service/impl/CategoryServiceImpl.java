package com.zeroone.star.supportinfo.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zeroone.star.project.dto.PageDTO;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.goodscategory.CategoryDTO;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.goodscategory.CategoryTreeNodeDTO;
import com.zeroone.star.project.query.j7.sysargs.supportinfo.goodscategory.CategoryQuery;
import com.zeroone.star.supportinfo.exception.ResourceNotFoundException;
import com.zeroone.star.supportinfo.mapper.CategoryMapper;
import com.zeroone.star.supportinfo.service.CategoryService;
import com.zeroone.star.supportinfo.entity.Category;
import com.zeroone.star.project.query.j7.sysargs.supportinfo.goodscategory.CategoryAddQuery;
import com.zeroone.star.project.query.j7.sysargs.supportinfo.goodscategory.CategoryUpdateQuery;
import com.zeroone.star.project.query.j7.sysargs.supportinfo.goodscategory.CategoryAddQuery;
import com.zeroone.star.project.query.j7.sysargs.supportinfo.goodscategory.CategoryUpdateQuery;

import com.zeroone.star.supportinfo.service.ICategoryService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
    @Override
    public CategoryDTO getById(String id) {
 }
 @Override
    public PageDTO<CategoryDTO> listAll(CategoryQuery query) {
        return null;
    }
   
 @Override
}
    public boolean updateCategory(CategoryUpdateQuery query) {
        Category category = new Category();
        BeanUtils.copyProperties(query, category);
        boolean success = this.updateById(category);
        if (!success && category.getId() != null) {
            throw new ResourceNotFoundException("修改失败：ID为" + category.getId() + "的类别不存在");
        }
        return success;
    }

}
    @Override
    public boolean insertCategory(CategoryAddQuery query) {
        Category category = new Category();
        BeanUtils.copyProperties(query, category);

        return this.save(category);
    }
}
    @Override
    public boolean deleteCategory(String id) {
        Category category = super.getById(id);
        if (category == null && id != null) {
            throw new ResourceNotFoundException("查询失败：ID为" + id + "的类别不存在");
        }
        return this.removeById(id);
    }
