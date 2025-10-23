package com.zeroone.star.controller.service;

import com.zeroone.star.mapper.CategoryMapper;
import com.zeroone.star.project.query.j7.sysargs.supportinfo.goodscategory.CategoryAddQuery;
import com.zeroone.star.project.query.j7.sysargs.supportinfo.goodscategory.CategoryUpdateQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

public interface CategoryService {


    // 更新类别：Query 转 Entity 后调用 updateById
    public boolean updateCategory(CategoryUpdateQuery query);
    public boolean insertCategory(CategoryAddQuery categoryAddQuery);

    public boolean deleteCategory(Integer id);
}