package com.zeroone.star.supportinfo.service.impl;

import cn.hutool.core.lang.UUID;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.often.MenuDTO;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.often.SaveOftenReqDTO;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.often.SaveOftenRespDTO;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.often.UserOftenDTO;
import com.zeroone.star.project.query.j7.sysargs.supportinfo.often.UserOftenQuery;
import com.zeroone.star.supportinfo.entity.Menu;
import com.zeroone.star.supportinfo.entity.Often;
import com.zeroone.star.supportinfo.mapper.MenuMapper;
import com.zeroone.star.supportinfo.mapper.OftenMapper;
import com.zeroone.star.supportinfo.service.IMenuService;
import com.zeroone.star.supportinfo.service.IOftenService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 菜单信息 服务实现类
 * </p>
 *
 * @author hh
 * @since 2025-10-24
 */
@Service
public class MenuServiceImpl extends ServiceImpl<MenuMapper, Menu> implements IMenuService {

    @Resource
    private OftenMapper oftenMapper;

    @Resource
    private IOftenService oftenService;
    /**
     * 获取用户可用的常用功能菜单
     *
     * @param userId 用户ID
     * @return 可用的菜单列表
     */
    @Override
    @Transactional(readOnly = true)
    public List<MenuDTO> getAvailableOftenMenus(String userId) {

        // 获取用户已配置的 key
        List<String> configuredKeys = oftenMapper.selectConfiguredKeys(userId);

        // 查询所有有 key 的菜单
        LambdaQueryWrapper<Menu> query = new LambdaQueryWrapper<>();
        query.isNotNull(Menu::getKey).ne(Menu::getKey, "");
        List<Menu> allMenus = this.list(query);

        List<MenuDTO> available = allMenus.stream()
                .filter(menu -> !configuredKeys.contains(menu.getKey()))
                .map(this::convertToMenuDTO)
                .collect(Collectors.toList());

        return available;
    }

    /**
     * 获取用户已配置的常用功能菜单（分页）
     *
     * @param query 查询参数
     * @return 分页的 UserOftenDTO 结果
     */
    @Override
    @Transactional(readOnly = true)
    public PageDTO<UserOftenDTO> getConfiguredOftenMenus(UserOftenQuery query) {
        String userId = query.getUserId();

        Page<Often> page = new Page<>(query.getPageIndex(), query.getPageSize());

        LambdaQueryWrapper<Often> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Often::getUser, userId);

        Page<Often> oftenPage = oftenMapper.selectPage(page, wrapper);
        return PageDTO.create(oftenPage, this::convertOftenToUserOftenDTO);
    }

    /**
     * 将 Often 实体转换为 UserOftenDTO
     */
    private UserOftenDTO convertOftenToUserOftenDTO(Often often) {
        UserOftenDTO dto = new UserOftenDTO();
        dto.setUserId(often.getUser());
        LambdaQueryWrapper<Menu> query = new LambdaQueryWrapper<>();
        query.eq(Menu::getKey, often.getKey());
        Menu menu = this.getOne(query);

        MenuDTO menuDTO = getMenuDTO(often, menu);

        dto.setMenus(Collections.singletonList(menuDTO));
        return dto;
    }

    private static MenuDTO getMenuDTO(Often often, Menu menu) {
        MenuDTO menuDTO = new MenuDTO();
        if (menu != null) {
            menuDTO.setId(menu.getId());
            menuDTO.setName(menu.getName());
            menuDTO.setKey(menu.getKey());
            menuDTO.setResource(menu.getResource());
            menuDTO.setIco(menu.getIco());
        } else {
            // 菜单已被删除或不存在
            menuDTO.setId("");
            menuDTO.setName(often.getName());
            menuDTO.setKey(often.getKey());
            menuDTO.setResource("");
            menuDTO.setIco("");
        }
        return menuDTO;
    }

    /**
     * 保存用户常用功能菜单
     *
     * @param reqDTO 请求参数
     * @return 保存结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public SaveOftenRespDTO saveUserOftenMenus(SaveOftenReqDTO reqDTO) {
        String userId = reqDTO.getUserId();
        List<String> keys = reqDTO.getMenuKeys();

        // 清空旧数据
        oftenMapper.deleteByUser(userId);

        if (keys == null || keys.isEmpty()) {
            SaveOftenRespDTO resp = new SaveOftenRespDTO();
            resp.setSuccess(true);
            resp.setMessage("保存成功!");
            return resp;
        }

        // 查询菜单
        LambdaQueryWrapper<Menu> menuQuery = new LambdaQueryWrapper<>();
        menuQuery.in(Menu::getKey, keys);
        List<Menu> menus = this.list(menuQuery);

        if (menus.isEmpty()) {
            SaveOftenRespDTO resp = new SaveOftenRespDTO();
            resp.setSuccess(false);
            resp.setMessage("未找到任何有效菜单");
            return resp;
        }

        // 构建 Often 实体
        List<Often> entities = menus.stream().map(menu -> {
            Often often = new Often();
            often.setId(UUID.randomUUID().toString().replace("-", ""));
            often.setUser(userId);
            often.setName(menu.getName());
            often.setKey(menu.getKey());
            return often;
        }).collect(Collectors.toList());

        // 批量插入
        try {
            if (oftenService.saveBatch(entities)) {
                SaveOftenRespDTO resp = new SaveOftenRespDTO();
                resp.setSuccess(true);
                resp.setMessage("保存成功!");
                return resp;
            } else {
                throw new RuntimeException("批量保存失败");
            }
        } catch (Exception e) {
            throw new RuntimeException("保存失败: " + e.getMessage(), e);
        }
    }

    private MenuDTO convertToMenuDTO(Menu menu) {
        MenuDTO dto = new MenuDTO();
        dto.setId(menu.getId());
        dto.setName(menu.getName());
        dto.setKey(menu.getKey());
        dto.setResource(menu.getResource());
        dto.setIco(menu.getIco());
        return dto;
    }
}
