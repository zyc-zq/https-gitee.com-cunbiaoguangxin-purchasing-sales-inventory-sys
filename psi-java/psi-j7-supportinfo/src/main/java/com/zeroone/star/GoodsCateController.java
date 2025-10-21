package com.zeroone.star;

import com.zeroone.star.project.dto.j7.sysargs.supportinfo.goodscategory.CategoryAddDTO;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.goodscategory.CategoryDTO;
import com.zeroone.star.project.j7.sysargs.supportinfo.goodscategory.GoodsCateApis;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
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

    @PostMapping
    @ApiOperation("新增商品类别")
    @Override
    public JsonVO<String> addCategory(@Validated @RequestBody CategoryAddDTO addCategoryDTO) {
        System.out.println(addCategoryDTO);
        return null;
    }
    @PutMapping
    @ApiOperation("更新商品类别")
    @Override
    public JsonVO<String> updateCategory(@Validated @RequestBody CategoryDTO CategoryDTO) {
        System.out.println(CategoryDTO);
        return null;
    }
    @DeleteMapping
    @ApiOperation("删除商品类别")
    @Override
    public JsonVO<String> deleteCategory(@RequestParam("id") String id) {
        System.out.println("get Id "+id);
        return null;
    }
}
