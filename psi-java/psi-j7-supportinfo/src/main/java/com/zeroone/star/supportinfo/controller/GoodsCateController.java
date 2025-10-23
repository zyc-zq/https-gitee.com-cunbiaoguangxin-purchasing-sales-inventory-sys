package com.zeroone.star.supportinfo.controller;

import com.zeroone.star.controller.service.CategoryService;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.goodscategory.CategoryAddDTO;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.goodscategory.CategoryDTO;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.goodscategory.CategoryTreeNodeDTO;
import com.zeroone.star.project.j7.sysargs.supportinfo.goodscategory.GoodsCateApis;
import com.zeroone.star.project.query.j7.sysargs.supportinfo.goodscategory.CategoryAddQuery;
import com.zeroone.star.project.query.j7.sysargs.supportinfo.goodscategory.CategoryQuery;
import com.zeroone.star.project.query.j7.sysargs.supportinfo.goodscategory.CategoryUpdateQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * 类名：GoodCateController
 * 包名：com.zeroone.star
 * 描述：
 * 作者：hh
 * 创建日期：2025/10/18
 * 版本号：V1.0
 */
@RestController
@RequestMapping("/category")
@Api(tags="商品类别")
public class GoodsCateController implements GoodsCateApis {
//    @Autowired
//    CategoryService categoryService;

    @Override
    public JsonVO<CategoryTreeNodeDTO> queryNameTree(Integer treeRootId) {
        return null;
    }

    @Override
    public JsonVO<CategoryDTO> queryById(String id) {
        return null;
    }

    @Override
    public JsonVO<PageDTO<CategoryDTO>> queryAll(CategoryQuery condition) {
        return null;
    }

    @Override
    public JsonVO<String> addCategory(CategoryAddDTO addCategoryDTO) {
        return null;
    }

    @Override
    public JsonVO<String> updateCategory(CategoryDTO categoryDTO) {
        return null;
    }

    @Override
    public JsonVO<String> deleteCategory(String id) {
        return null;
    }

//    @PostMapping
//    @ApiOperation("新增商品类别")
//    @Override
//    public JsonVO<String> addCategory(@Validated @RequestBody CategoryAddDTO addCategoryDTO) {
//        //把dto转换为query
//        CategoryAddQuery categoryAddQuery=new CategoryAddQuery();
//        BeanUtils.copyProperties(addCategoryDTO,categoryAddQuery);
//        if(categoryService.insertCategory(categoryAddQuery)){
//            return JsonVO.success(addCategoryDTO.toString());
//        }else{
//            return JsonVO.fail(addCategoryDTO.toString());
//        }
//    }
//    @PutMapping
//    @ApiOperation("更新商品类别")
//    @Override
//    public JsonVO<String> updateCategory(@Validated @RequestBody CategoryDTO categoryDTO) {
//        CategoryUpdateQuery query=new CategoryUpdateQuery();
//        BeanUtils.copyProperties(categoryDTO,query);
//        if(categoryService.updateCategory(query)){
//            return JsonVO.success(categoryDTO.toString());
//        }else{
//            return JsonVO.fail(categoryDTO.toString());
//        }
//    }
//    @DeleteMapping
//    @ApiOperation("删除商品类别")
//    @Override
//    public JsonVO<String> deleteCategory(@RequestParam("id") String id) {
//        try {
//            Integer realId = Integer.parseInt(id);
//            if (categoryService.deleteCategory(realId)) {
//                return JsonVO.success(id);
//            } else {
//                return JsonVO.fail("试图删除此id时失败"+realId);
//            }
//        } catch (NumberFormatException e) {
//            return JsonVO.fail("id格式错误，必须为数字");
//        }
//    }
}
