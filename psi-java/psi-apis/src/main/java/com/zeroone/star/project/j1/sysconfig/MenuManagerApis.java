package com.zeroone.star.project.j1.sysconfig;

import com.zeroone.star.project.dto.j1.sysconfig.MenuDeleteDTO;
import com.zeroone.star.project.dto.j1.sysconfig.MenuUpdateDTO;
import com.zeroone.star.project.vo.JsonVO;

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
     * 修改指定菜单
     * @param dto 修改对象
     * @return
     */
    JsonVO<String> modifyMenu(MenuUpdateDTO dto);

    /**
     * 删除指定菜单
     * @param dto 删除对象
     * @return
     */
    JsonVO<String> deleteMenu(MenuDeleteDTO dto);
}
