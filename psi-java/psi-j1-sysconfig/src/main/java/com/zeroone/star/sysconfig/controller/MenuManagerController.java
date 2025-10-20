package com.zeroone.star.sysconfig.controller;

import com.zeroone.star.project.dto.j1.sysconfig.MenuDeleteDTO;
import com.zeroone.star.project.dto.j1.sysconfig.MenuUpdateDTO;
import com.zeroone.star.project.j1.sysconfig.MenuManagerApis;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/menu-manager")
@Api("菜单管理")
@Validated
public class MenuManagerController implements MenuManagerApis {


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
