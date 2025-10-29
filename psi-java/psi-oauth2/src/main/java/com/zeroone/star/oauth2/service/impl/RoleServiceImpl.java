package com.zeroone.star.oauth2.service.impl;

import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zeroone.star.oauth2.entity.Role;
import com.zeroone.star.oauth2.mapper.RoleMapper;
import com.zeroone.star.oauth2.service.IRoleService;
import jdk.nashorn.internal.ir.annotations.Reference;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 角色表 服务实现类
 * </p>
 * @author 阿伟
 */
@Service
@Slf4j
public class RoleServiceImpl extends ServiceImpl<RoleMapper, Role> implements IRoleService {

    @Resource
    private RoleMapper roleMapper;

    @Override
    public List<Role> listRoleByUserId(int userId) {
        return baseMapper.selectByUserId(userId);
    }

    @Override
    public List<Role> listRoleByMenuPath(String path) {
        List<Role> roles = roleMapper.selectList(null);
        for (Role role : roles) {
            System.out.println(role.getRoot());
        }
        return roles;//.stream()
//                .filter(role -> {
//                    try {
//                        JSONArray rootArray = new JSONArray(role.getRoot());
//                        for (int i = 0; i < rootArray.size(); i++) {
//                            JSONObject moduleObj = rootArray.getJSONObject(i);
//                            if (path.contains("/" + moduleObj.getStr("module") + "/")) {
//                                return true;
//                            }
//                        }
//                    } catch (Exception e) {
//                        log.error("解析角色权限失败: roleId={}", role.getId(), e);
//                    }
//                    return false;
//                })
//                .collect(Collectors.toList());

//        return baseMapper.selectByMenuPath(path);
    }
}
