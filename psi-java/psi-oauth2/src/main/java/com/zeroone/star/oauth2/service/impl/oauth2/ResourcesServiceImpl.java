package com.zeroone.star.oauth2.service.impl.oauth2;



import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import com.zeroone.star.oauth2.entity.Menu;
import com.zeroone.star.oauth2.entity.Role;
import com.zeroone.star.oauth2.service.IMenuService;
import com.zeroone.star.oauth2.service.IRoleService;
import com.zeroone.star.project.constant.RedisConstant;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import java.util.*;
import java.util.concurrent.TimeUnit;

/**
 * <p>
 * 描述：资源与角色缓存初始化服务
 * </p>
 * <p>版权：&copy;01星球</p>
 * <p>地址：01星球总部</p>
 * @author 阿伟学长
 * @version 1.0.0
 */
@Service
@Slf4j
public class ResourcesServiceImpl {
    @Resource
    private RedisTemplate<String, Object> redisTemplate;
    @Resource
    private IMenuService menuService;
    @Resource
    private IRoleService roleService;

    /**
     * 加载资源与角色缓存
     * @param isClearCacheBeforeLoad 加载前是否清除缓存
     */
    public void loadData(boolean isClearCacheBeforeLoad) {
        // 1. 清除旧缓存
        if (isClearCacheBeforeLoad) {
            redisTemplate.delete(RedisConstant.RESOURCE_ROLES_MAP);
        }

        // 定义缓存映射：key=菜单key（如extryForm），value=角色名称列表
        Map<String, List<String>> resourceRolesMap = new TreeMap<>();

        // 2. 查菜单（只查resource，不修改原有方法）
        List<Menu> tMenus = menuService.listAllLinkUrl();
        if (tMenus == null || tMenus.isEmpty()) {
            log.warn("未查询到任何菜单，缓存加载终止");
            return;
        }

        tMenus.forEach(menu -> {
            String resource = menu.getResource();
            if (resource == null || resource.equals("#group")) { // 跳过分组菜单
                log.debug("菜单resource无效[{}]，跳过", resource);
                return;
            }

            // 3. 从resource提取菜单key（如：/room/extryForm → extryForm）
            String menuKey = resource.substring(resource.lastIndexOf("/") + 1).trim();
            if (menuKey.isEmpty()) {
                log.debug("菜单resource[{}]无法提取key，跳过", resource);
                return;
            }

            // 4. 查该菜单对应的角色（用resource查，不修改原有方法）
            List<Role> rolesMenu = roleService.listRoleByMenuPath(resource);
            if (rolesMenu == null || rolesMenu.isEmpty()) {
                log.debug("菜单key[{}]未关联角色，跳过", menuKey);
                return;
            }

            List<String> roles = new ArrayList<>();
            rolesMenu.forEach(role -> {
                // 跳过无效角色
                if (role == null || role.getRoot() == null || role.getRoot().trim().isEmpty()) {
                    log.warn("角色ID[{}]权限数据无效，跳过", role != null ? role.getId() : "null");
                    return;
                }

                try {
                    // 5. 解析角色root，提取module（如extry）
                    String[] parts = role.getRoot().split("\"module\"\\s*:\\s*\"");
                    for (int i = 1; i < parts.length; i++) {
                        int endIndex = parts[i].indexOf("\"");
                        if (endIndex == -1) continue;
                        String module = parts[i].substring(0, endIndex).trim(); // 提取到module：extry

                        // 6. 匹配规则：menuKey（extryForm）包含module（extry）
                        if (menuKey.startsWith(module)) {
                            roles.add(role.getName());
                            log.debug("匹配成功：角色[{}] → 菜单key[{}]（module[{}]匹配）",
                                    role.getName(), menuKey, module);
                            break; // 一个角色匹配一次即可
                        }
                    }
                } catch (Exception e) {
                    log.error("解析角色权限失败: roleId={}, root={}", role.getId(), role.getRoot(), e);
                }
            });

            // 7. 去重并存入缓存
            if (!roles.isEmpty()) {
                List<String> uniqueRoles = new ArrayList<>(new LinkedHashSet<>(roles));
                resourceRolesMap.put(menuKey, uniqueRoles);
                log.debug("菜单key[{}]关联角色：{}", menuKey, uniqueRoles);
            }
        });

        // 8. 写入Redis
        if (!resourceRolesMap.isEmpty()) {
            redisTemplate.opsForHash().putAll(RedisConstant.RESOURCE_ROLES_MAP, resourceRolesMap);
            redisTemplate.expire(RedisConstant.RESOURCE_ROLES_MAP, 8, TimeUnit.HOURS);
            log.info("缓存加载完成！共缓存{}个菜单的权限关系", resourceRolesMap.size());
        } else {
            log.warn("未匹配到任何菜单-角色关系，未写入Redis");
        }
    }



    @PostConstruct
    public void init() {
        loadData(false);
    }
}
