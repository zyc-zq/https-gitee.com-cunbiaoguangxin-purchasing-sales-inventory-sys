package com.zeroone.star.supportinfo.service;

import com.zeroone.star.project.query.j7.sysargs.supportinfo.goodscategory.CategoryAddQuery;
import com.zeroone.star.project.query.j7.sysargs.supportinfo.goodscategory.CategoryUpdateQuery;

public interface CategoryService {


    // 更新类别：Query 转 Entity 后调用 updateById
    public boolean updateCategory(CategoryUpdateQuery query);
    public boolean insertCategory(CategoryAddQuery categoryAddQuery);

    public boolean deleteCategory(Integer id);
}