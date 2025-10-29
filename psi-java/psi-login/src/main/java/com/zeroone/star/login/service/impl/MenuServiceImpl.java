package com.zeroone.star.login.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zeroone.star.login.entity.Menu;
import com.zeroone.star.login.mapper.MenuMapper;
import com.zeroone.star.login.service.IMenuService;
import com.zeroone.star.project.utils.tree.TreeNode;
import com.zeroone.star.project.utils.tree.TreeNodeMapper;
import com.zeroone.star.project.utils.tree.TreeUtils;
import com.zeroone.star.project.vo.login.MenuTreeVO;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 描述：定义一个Menu数据到MenuTreeNode的属性映射配器
 * </p>
 * <p>版权：&copy;01星球</p>
 * <p>地址：01星球总部</p>
 * @author 阿伟学长
 * @version 1.0.0
 */
//class MenuTreeNodMapper implements TreeNodeMapper<Menu> {
//    @Override
//    public TreeNode objectMapper(Menu menu) {
//        MenuTreeVO treeNode = new MenuTreeVO();
//        // 首先设置TreeNode计算层数使用属性
//        treeNode.setTnId(menu.getId());
//        if (menu.getPid() == null) {
//            treeNode.setTnPid(null);
//        } else {
//            treeNode.setTnPid(menu.getPid());
//        }
//        // 设置扩展属性
//        treeNode.setId(menu.getId());
//        treeNode.setIco(menu.getIco());
//        treeNode.setText(menu.getName());
//        treeNode.setHref(menu.getResource());
//        treeNode.setPid(menu.getPid());
//        return treeNode;
//    }
//}

/**
 * <p>
 * 菜单 服务实现类
 * </p>
 * @author MRME39
 */
@Service
public class MenuServiceImpl extends ServiceImpl<MenuMapper, Menu> implements IMenuService {

    @Override
    public List<MenuTreeVO> listMenuByRoleName(List<String> roleNames) {
        //1 定义一个存储数据库查询菜单数据的容器
        List<MenuTreeVO> menus = new ArrayList<>();
        //2 遍历获取权限标识获取所有的菜单列表
        roleNames.forEach(roleName -> {
            List<Menu> tMenus = baseMapper.selectByRoleName(roleName);
            //获取子节点
            for(Menu m : tMenus){
                MenuTreeVO temp = new MenuTreeVO();
                m.setChildren(baseMapper.selectChildrenById(m.getId()));
                temp.setId(m.getId());
                temp.setPid(m.getPid());
                temp.setText(m.getName());
                temp.setHref(m.getResource());
                temp.setIco(m.getIco());
                temp.setChildren(m.getChildren());
                menus.add(temp);
            }
        });
        return menus;
    }
}
