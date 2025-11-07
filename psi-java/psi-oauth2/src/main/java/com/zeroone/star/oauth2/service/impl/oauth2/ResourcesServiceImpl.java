package com.zeroone.star.oauth2.service.impl.oauth2;



import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import com.zeroone.star.oauth2.entity.Menu;
import com.zeroone.star.oauth2.entity.Role;
import com.zeroone.star.oauth2.mapper.RoleMapper;
import com.zeroone.star.oauth2.service.IMenuService;
import com.zeroone.star.oauth2.service.IRoleService;
import com.zeroone.star.project.constant.RedisConstant;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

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

    @Resource
    private RoleMapper roleMapper;

    /**
     * 实现角色权限的缓存
     * Redis 结构：key=RedisConstant.RESOURCE_ROLES_MAP（总Hash键），
     * field=权限的url，value=对应角色的keyword的集合
     */
    public void loadData(boolean isClearCacheBeforeLoad) {
        // 1. 清除旧缓存（直接删除总Hash键，一次性清理所有角色权限缓存）
        if (isClearCacheBeforeLoad) {
            redisTemplate.delete(RedisConstant.RESOURCE_ROLES_MAP);
            log.info("已清除旧缓存：{}", RedisConstant.RESOURCE_ROLES_MAP);
        }

        // 2. 批量收集所有角色的 fun id + 角色-Id映射（避免循环查库）
        List<Role> roles = roleService.listRoleByMenuPath(null);

        if (CollectionUtils.isEmpty(roles)) {
            log.warn("未查询到任何角色，无需加载缓存");
            return;
        }

        //keyword->func_perm的ids进行对应，遇见不一样的，将他的url添加到List里，
        // 然后把当前角色的keyword加到value集合里

        //角色和funid的对应
        Map<String, List<Integer>> roleToFunIdsMap = new HashMap<>(roles.size()); // 角色keyword→funId列表
        Set<Integer> allFunIds = new HashSet<>(); // 所有funId去重（批量查name用）

        for (Role role : roles) {
            String keyword = role.getKeyword();
            String rootJson = role.getRoot();
            List<Integer> funIds = extractFunIdsToIntegerList(rootJson);

            if (!CollectionUtils.isEmpty(funIds)) {
                roleToFunIdsMap.put(keyword, funIds);
                allFunIds.addAll(funIds);
            }
        }

        // 3. 一次性查询所有funId对应的Name（仅1次SQL，核心优化）
        if (allFunIds.isEmpty()) {
            log.warn("所有角色均无功能权限，未写入Redis");
            return;
        }
        List<String> allUrls = roleMapper.selectNameByIds(new ArrayList<>(allFunIds));
        if (CollectionUtils.isEmpty(allUrls)) {
            log.warn("未查询到任何功能权限name，未写入Redis");
            return;
        }

        // 4. 构建：funId→url的映射（确保顺序一致，MyBatis默认与入参id顺序一致）
        List<Integer> allFunIdList = new ArrayList<>(allFunIds);
        Map<Integer, String> funIdToUrlMap = new HashMap<>(allFunIdList.size());
        for (int i = 0; i < allFunIdList.size() && i < allUrls.size(); i++) {
            Integer funId = allFunIdList.get(i);
            String Url = allUrls.get(i);
            if (Url != null && !Url.trim().isEmpty()) {
                funIdToUrlMap.put(funId, Url.trim());
            }
        }

        //权限的url 对应 role的keyword集合
        //通过遍历role里的funid去找每一个url，不在Map里作为键的，就加上然后给
        Map<String, List<String>> rolePermissionHash = new HashMap<>(roleToFunIdsMap.size());
        //keyword和funid的对应
        for (Map.Entry<String, List<Integer>> entry : roleToFunIdsMap.entrySet()) {

            List<Integer> funIds = entry.getValue();
            String key = entry.getKey();
            for (Integer funId : funIds) {
                //所有符合的键
                List<String> keys=new ArrayList<>();
                String url = funIdToUrlMap.get(funId);
                if ( url!= null && !rolePermissionHash.containsKey(url)) {
                    keys.add(key);
                    rolePermissionHash.put(url, keys);
                }else if (rolePermissionHash.containsKey(url)) {
                    keys.add(key);
                }
            }

        }

        // 6. 写入Redis（核心：单层Hash结构，总键=RESOURCE_ROLES_MAP）
        if (!rolePermissionHash.isEmpty()) {
            // 批量写入Hash：key=总键，field=keyword，value=name集合JSON
            redisTemplate.opsForHash().putAll(RedisConstant.RESOURCE_ROLES_MAP, rolePermissionHash);

            log.info("缓存加载完成！总Hash键：{}，共缓存{}个角色的权限集合",
                    RedisConstant.RESOURCE_ROLES_MAP, rolePermissionHash.size());
        } else {
            log.warn("未匹配到任何角色-权限关系，未写入Redis");
        }
    }


    /**
     * 从 JSON 字符串中提取 fun 数组下的 id，并转换为 List<Integer>
     * @param json 包含 fun 数组的 JSON 字符串（如 role.getRoot() 的返回值）
     * @return fun 下的 id 列表（Integer 类型），无数据时返回空 List，不返回 null
     */
    public static List<Integer> extractFunIdsToIntegerList(String json) {
        List<Integer> funIdList = new ArrayList<>();
        // 1. 先校验 JSON 合法性（空值直接返回空 List）
        if (json == null || json.trim().isEmpty()) {
            log.debug("提取 fun id 失败：传入的 JSON 为空");
            return funIdList;
        }

        // 2. 定位 fun 数组的起始位置（忽略空格、换行）
        String funStartMarker = "\"fun\"\\s*:\\s*\\[";
        String[] funParts = json.split(funStartMarker);
        if (funParts.length < 2) {
            log.debug("提取 fun id 失败：JSON 中未找到 fun 数组");
            return funIdList;
        }

        // 3. 精准截取 fun 数组的内容（避免被嵌套的 ] 干扰）
        String funPart = funParts[1];
        int braceCount = 0; // 统计 {} 层数，处理 fun 元素内的嵌套对象
        StringBuilder funContent = new StringBuilder();
        for (char c : funPart.toCharArray()) {
            if (c == '{') {
                braceCount++;
            } else if (c == '}') {
                braceCount--;
            } else if (c == ']' && braceCount == 0) {
                break; // 找到 fun 数组的闭合 ]，停止截取
            }
            funContent.append(c);
        }

        // 4. 提取 funContent 中的所有 id，并转换为 Integer
        String[] idParts = funContent.toString().split("\"id\"\\s*:\\s*");
        for (int i = 1; i < idParts.length; i++) {
            String part = idParts[i];
            String idStr = "";

            // 处理两种 id 格式：字符串型（"123"）和数字型（123）
            if (part.startsWith("\"")) {
                // 字符串型：从第二个 " 开始，到下一个 " 结束（去掉引号）
                int endQuoteIdx = part.indexOf("\"", 1);
                if (endQuoteIdx != -1) {
                    idStr = part.substring(1, endQuoteIdx).trim();
                }
            } else {
                // 数字型：到第一个 , 或 } 结束（避免包含其他字段）
                int endIdx = Math.min(part.indexOf(","), part.indexOf("}"));
                endIdx = endIdx == -1 ? part.length() : endIdx;
                idStr = part.substring(0, endIdx).trim();
            }

            // 5. 字符串 id 转 Integer，处理异常（避免非数字导致崩溃）
            if (!idStr.isEmpty()) {
                try {
                    funIdList.add(Integer.valueOf(idStr));
                } catch (NumberFormatException e) {
                    log.warn("fun id 格式错误，跳过非法值：{}", idStr, e);
                }
            }
        }

        return funIdList;
    }

    @PostConstruct
    public void init() {
        loadData(false);
    }
}
