package com.zeroone.star.project.j1.sysconfig;

import com.zeroone.star.project.dto.j1.sysconfig.MenuAddDTO;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.project.vo.j1.sysconfig.MenuDetailVO;

/**
 * <p>
 * 描述：菜单管理
 * </p>
 *
 * @author heavydrink
 * @version 1.0.0
 */
public interface MenuManagerApis {
    /**
    * 新增菜单
    */
    JsonVO<String> addMenu(MenuAddDTO dto);


    /**
     * 获取指定菜单详情
    */
    JsonVO<MenuDetailVO> getMenuById(Integer id);

}
