package com.zeroone.star.sysconfig.controller;

import com.zeroone.star.project.dto.j1.sysconfig.MenuAddDTO;
import com.zeroone.star.project.j1.sysconfig.MenuManagerApis;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.project.vo.j1.sysconfig.MenuDetailVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/menu-manager")
@Api("菜单管理")
public class MenuManagerController implements MenuManagerApis {
    /**
     * 新增菜单
     * @param dto 新增对象
     * @return 响应结果
     */
    @PostMapping("/add-menu")
    @ApiOperation(value = "新增菜单")
    @Override
    public JsonVO<String> addMenu(@RequestBody MenuAddDTO dto) {
        return null;
    }

    /**
     * 获取指定菜单详情
     * @param id 菜单id
     * @return 菜单详情
     */
    @GetMapping("/get-by-id/{id}")
    @ApiOperation(value = "根据id查询菜单详情")
    @Override
    public JsonVO<MenuDetailVO> getMenuById(@PathVariable Integer id) {
        return null;
    }
}
