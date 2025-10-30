package com.zeroone.star.login.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zeroone.star.login.entity.Menu;
import com.zeroone.star.project.vo.login.MenuTreeVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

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
     * 通过id来获取对应包含的子节点
     * @param id 父节点菜单id
     * @return 返回菜单列表
     */
    List<MenuTreeVO> selectChildrenById(String id);

    /**
     * 通过角色名称来获取功能数据
     * @param roleName 角色名称
     * @return
     */
    String selectRootByName(String roleName);
}
