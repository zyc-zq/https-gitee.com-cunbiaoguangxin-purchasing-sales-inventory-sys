package com.zeroone.star.login.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.zeroone.star.login.entity.Menu;
import com.zeroone.star.login.mapper.MenuMapper;
import com.zeroone.star.login.service.IMenuService;
import com.zeroone.star.project.vo.login.MenuTreeVO;
import lombok.Data;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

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
        //到这里获取的是role中的name，我们要再通过name来查询root
        roleNames.forEach(roleName -> {
            String root = baseMapper.selectRootByName(roleName);
            //处理解析root
            List<String> roots = analyroot(root);
            for(String role : roots){
                List<Menu> tMenus = baseMapper.selectByRoleName(role);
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
            }
        });
        return menus;
    }
    public List<String> analyroot(String root) {
        // 定义Permission类来映射JSON结构

        List<String> result = new ArrayList<>();
        ObjectMapper objectMapper = new ObjectMapper();

        try {
            // 解析JSON字符串为Permission对象列表
            List<Permission> permissions = objectMapper.readValue(root,
                    objectMapper.getTypeFactory().constructCollectionType(List.class, Permission.class));

            // 遍历每个权限对象
            for (Permission permission : permissions) {
                String module = permission.getModule();

                // 添加纯module到结果列表
                result.add(module);

                // 遍历data中的每个权限字段
                Map<String, Boolean> data = permission.getData();
                for (Map.Entry<String, Boolean> entry : data.entrySet()) {
                    String permissionKey = entry.getKey();
                    Boolean hasPermission = entry.getValue();

                    // 如果权限为true，则添加 module|permissionKey 到结果列表
                    if (hasPermission != null && hasPermission) {
                        result.add(module + "|" + permissionKey);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            // 根据实际需求处理异常，可以返回空列表或抛出运行时异常
        }

        return result;
    }
    @Data
    public static class Permission {
        private String name;
        private String module;
        private Map<String, Boolean> data;
    }

}
