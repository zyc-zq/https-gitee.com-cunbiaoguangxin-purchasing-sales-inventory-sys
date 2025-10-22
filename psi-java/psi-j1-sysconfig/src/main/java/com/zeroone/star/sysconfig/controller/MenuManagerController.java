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
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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
}
