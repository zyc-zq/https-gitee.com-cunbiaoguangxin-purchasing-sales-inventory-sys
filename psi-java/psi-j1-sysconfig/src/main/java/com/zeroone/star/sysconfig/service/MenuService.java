package com.zeroone.star.sysconfig.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.zeroone.star.project.dto.j1.sysconfig.MenuAddDTO;
import com.zeroone.star.project.dto.j1.sysconfig.MenuDeleteDTO;
import com.zeroone.star.project.dto.j1.sysconfig.MenuUpdateDTO;
import com.zeroone.star.project.vo.j1.sysconfig.MenuDetailVO;
import com.zeroone.star.sysconfig.entity.MenuDO;

import javax.validation.Valid;

/**
 * 菜单组件服务接口
 *
 * @author hui_cheng12
 * @version 1.0
 */
public interface MenuService extends IService<MenuDO> {

    /**
     * 修改目录组件
     * @param menuUpdateDTO
     * @returns
     */
    String updateMenu(MenuUpdateDTO menuUpdateDTO);

    /**
     * 删除目录组件
     * @param menuDeleteDTO
     * @return
     */
    String deleteMenu(MenuDeleteDTO menuDeleteDTO);

    MenuDetailVO getMenuById(Integer id);

    String addMenu( MenuAddDTO dto);
}
