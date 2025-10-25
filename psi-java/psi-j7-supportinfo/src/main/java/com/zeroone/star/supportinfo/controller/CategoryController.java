package com.zeroone.star.supportinfo.controller;


import com.zeroone.star.supportinfo.service.CategoryService;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.goodscategory.CategoryAddDTO;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.goodscategory.CategoryDTO;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.goodscategory.CategoryTreeNodeDTO;
import com.zeroone.star.project.j7.sysargs.supportinfo.goodscategory.GoodsCateApis;
import com.zeroone.star.project.query.j7.sysargs.supportinfo.goodscategory.CategoryAddQuery;
import com.zeroone.star.project.query.j7.sysargs.supportinfo.goodscategory.CategoryQuery;
import com.zeroone.star.project.query.j7.sysargs.supportinfo.goodscategory.CategoryUpdateQuery;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.supportinfo.service.ICategoryService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * 类名：CategoryController
 * 包名：com.zeroone.star
 * 描述：
 * 作者：hh
 * 创建日期：2025/10/18
 * 版本号：V1.0
 */
@RestController
@RequestMapping("/category")
@Api(tags="商品类别")
public class CategoryController implements GoodsCateApis {



    @Resource
    ICategoryService categoryService;

    @GetMapping("/query-tree")
    @ApiOperation(value = "查询商品类型树")
    @ApiImplicitParam(name = "treeRootId",value = "查询商品树的根节点ID",required = true,example = "0")
    @Override
    public JsonVO<CategoryTreeNodeDTO> queryNameTree(@RequestParam("treeRootId") String treeRootId) {
        CategoryTreeNodeDTO root=categoryService.getNameTree(treeRootId);
        System.out.println(root);
        return JsonVO.success(root);
    }

    @GetMapping("/query-by-id")
    @ApiOperation(value = "获取商品类别详情")
    @ApiImplicitParam(name = "id",value = "查询单个商品id",required = true,example = "1")
    @Override

    public JsonVO<CategoryDTO> queryById(@RequestParam("id") String id){
        return  JsonVO.success(categoryService.getById(id));
    }


    //根据名称关键字模糊查询商品类型，如果不输入名称则为返回全部商品类别
    @GetMapping("/query-all")
    @ApiOperation(value = "获取商品类别列表")
    @Override
    public JsonVO<PageDTO<CategoryDTO>> queryAll(CategoryQuery condition) {
        return JsonVO.success(categoryService.listAll(condition));
    }


    @PostMapping("/add")
    @ApiOperation("新增商品类别")
    @Override
    public JsonVO<String> addCategory(@Validated @RequestBody CategoryAddDTO addCategoryDTO) {
        
        //把dto转换为query
        CategoryAddQuery categoryAddQuery=new CategoryAddQuery();
        BeanUtils.copyProperties(addCategoryDTO,categoryAddQuery);
        if(categoryService.insertCategory(categoryAddQuery)){
            return JsonVO.success(addCategoryDTO.toString());
        }else{
            return JsonVO.fail(addCategoryDTO.toString());
        }
    }
    @PutMapping("/update")
    @ApiOperation("更新商品类别")
    @Override
    public JsonVO<String> updateCategory(@Validated @RequestBody CategoryDTO categoryDTO) {
        CategoryUpdateQuery query=new CategoryUpdateQuery();
        BeanUtils.copyProperties(categoryDTO,query);
        if(categoryService.updateCategory(query)){
            return JsonVO.success(categoryDTO.toString());
        }else{
            return JsonVO.fail(categoryDTO.toString());
        }
    }
   
    @DeleteMapping("/delete")
    @ApiOperation("删除商品类别")
    @Override
    public JsonVO<String> deleteCategory(@RequestParam("id") String id) {
       
        try {
            if (categoryService.deleteCategory(id)) {
                return JsonVO.success(id);
            } else {
                return JsonVO.fail("试图删除此id时失败"+id);
            }
        } catch (NumberFormatException e) {
            return JsonVO.fail("id格式错误，必须为数字");
        }

    }
}
