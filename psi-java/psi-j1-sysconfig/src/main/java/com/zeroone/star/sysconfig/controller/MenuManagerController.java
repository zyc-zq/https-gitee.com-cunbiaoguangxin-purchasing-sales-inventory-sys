package com.zeroone.star.sysconfig.controller;

import com.zeroone.star.project.dto.j1.sysconfig.MenuDeleteDTO;
import com.zeroone.star.project.dto.j1.sysconfig.MenuUpdateDTO;
import com.zeroone.star.project.j1.sysconfig.MenuManagerApis;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PutMapping;

public class MenuManagerController implements MenuManagerApis {


    /**
     * 修改目录列表
     * @param dto 修改对象
     * @return
     */
    @PutMapping("/menu")
    @ApiOperation(value = "修改目录")
    @Override
    public JsonVO<String> modifyMenu(MenuUpdateDTO dto) {
        return null;
    }

    /**
     * 删除目录列表
     * @param dto 删除对象
     * @return
     */
    @DeleteMapping("/menu")
    @ApiOperation(value = "删除目录")
    @Override
    public JsonVO<String> deleteMenu(MenuDeleteDTO dto) {
        return null;
    }
}
