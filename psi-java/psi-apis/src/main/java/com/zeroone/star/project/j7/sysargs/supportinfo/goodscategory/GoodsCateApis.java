package com.zeroone.star.project.j7.sysargs.supportinfo.goodscategory;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.goodscategory.CategoryDTO;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.goodscategory.CategoryTreeNodeDTO;
import com.zeroone.star.project.query.j7.sysargs.supportinfo.goodscategory.CategoryQuery;
import com.zeroone.star.project.vo.JsonVO;

/**
 * 类名：GoodCateApis
 * 包名：com.zeroone.star.project.j7.sysargs.supportinfo.goodcategory
 * 描述：商品类别接口
 * 作者：hh
 * 创建日期：2025/10/18
 * 版本号：V1.0
 */
public interface GoodsCateApis {
    //获取商品名称树
    JsonVO<CategoryTreeNodeDTO> queryNameTree(Integer treeRootId);

    //获取指定类别详情
    JsonVO<CategoryDTO> queryById(String id);

    //条件查询
    JsonVO<PageDTO<CategoryDTO>> queryAll(CategoryQuery condition);
}
