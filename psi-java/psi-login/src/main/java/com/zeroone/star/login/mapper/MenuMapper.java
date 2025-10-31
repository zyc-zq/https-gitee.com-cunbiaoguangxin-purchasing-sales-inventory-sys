package com.zeroone.star.login.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zeroone.star.login.entity.Menu;
import com.zeroone.star.project.vo.login.Fun;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * <p>
 * 菜单 Mapper 接口
 * </p>
 * @author MRME39
 */
@Mapper
public interface MenuMapper extends BaseMapper<Menu> {
    /**
     * 通过角色名获取对应的菜单资源
     * @param roleName 角色名
     * @return 返回菜单列表
     */
    List<Menu> selectByRoleName(String roleName);

    /**
     * 通过角色名称来获取功能数据
     * @param roleName 角色名称
     * @return
     */
    String selectRootByName(String roleName);

    /**
     * 通过菜单id获取对应菜单的功能名
     * @param id 菜单id
     * @return
     */
    List<Fun> selectFunById(String id);

    /**
     * 通过菜单id获取对应菜单数据
     * @param id 菜单id
     * @return
     */
    Menu selectByRootId(String id);
}
