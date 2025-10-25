package com.zeroone.star.sysconfig.controller;


import com.zeroone.star.project.dto.j1.sysconfig.MenuDeleteDTO;
import com.zeroone.star.project.dto.j1.sysconfig.MenuListDTO;
import com.zeroone.star.project.dto.j1.sysconfig.MenuUpdateDTO;
import com.zeroone.star.project.j1.sysconfig.MenuManagerApis;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.project.vo.j1.sysconfig.MenuListVO;
import com.zeroone.star.project.vo.j1.sysconfig.MenuNameTreeVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.BeanUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;

import com.zeroone.star.project.dto.j1.sysconfig.MenuAddDTO;
import com.zeroone.star.project.j1.sysconfig.MenuManagerApis;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.project.vo.j1.sysconfig.MenuDetailVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;


@RestController
@RequestMapping("/menu-manager")
@Api(tags="菜单管理")
@Validated
public class MenuManagerController implements MenuManagerApis {



    /**
     * 获取菜单树
     * @author ye
     * @return
     */
    @Override
    @GetMapping("/query-menuTree")
    @ApiOperation(value = "获取菜单名称树")
    public JsonVO<List<MenuNameTreeVO>> queryMenuNameTree() {
        return null;
    }


    /**
     * 获取菜单列表
     * @author  ye
     * @param
     * @return
     */
    @Override
    @GetMapping("/query-menuList")
    @ApiOperation(value = "获取菜单列表")
    public JsonVO<List<MenuListVO>> queryMenuList() {
        return null;
    }



    /**
     * 修改指定菜单
     * @param dto 修改对象
     * @return
     */
    @PutMapping("/modify-menu")
    @ApiOperation(value = "修改指定菜单")
    @Override
    public JsonVO<String> modifyMenu(MenuUpdateDTO dto) {
        return null;
    }

    /**
     * 新增菜单
     * @param dto 新增对象
     * @return 响应结果
     */
    @PostMapping("/add-menu")
    @ApiOperation(value = "新增菜单")
    @Override
    public JsonVO<String> addMenu(@RequestBody  @Valid MenuAddDTO dto) {
        // 1. 保存菜单到数据库
        Menu menu = new Menu();
        BeanUtils.copyProperties(dto, menu);
        menuService.save(menu);

        // 2. 删除父菜单子菜单缓存
        String parentCacheKey = "menu:children:" + dto.getPid();
        redisTemplate.delete(parentCacheKey);

        // 3. 删除全量菜单树缓存
        redisTemplate.delete("menu:tree");

        // 4. 删除角色菜单缓存
        Set<String> roleMenuKeys = redisTemplate.keys("role:menus:*");
        if (roleMenuKeys != null && !roleMenuKeys.isEmpty()) {
            redisTemplate.delete(roleMenuKeys);
        }

        return JsonVO.success("菜单新增成功");
    }

    /**

     * 删除指定菜单
     * @param dto 删除对象
     * @return
     */
    @DeleteMapping("/delete-menu")
    @ApiOperation(value = "删除指定菜单")
    @Override
    public JsonVO<String> deleteMenu(MenuDeleteDTO dto) {
        return null;
    }


    /*
     * 获取指定菜单详情
     * @param id 菜单id
     * @return 菜单详情
     */
    @GetMapping("/get-by-id/{id}")
    @ApiOperation(value = "获取指定菜单详情")
    @Override
    public JsonVO<MenuDetailVO> getMenuById(@PathVariable Integer id) {
        return null;
    }
}
