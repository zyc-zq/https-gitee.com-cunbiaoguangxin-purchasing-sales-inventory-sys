package com.zeroone.star.sysconfig.service.impl;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zeroone.star.project.dto.j1.sysconfig.MenuAddDTO;
import com.zeroone.star.project.dto.j1.sysconfig.MenuDeleteDTO;
import com.zeroone.star.project.dto.j1.sysconfig.MenuUpdateDTO;
import com.zeroone.star.project.vo.j1.sysconfig.MenuDetailVO;
import com.zeroone.star.sysconfig.entity.MenuDO;
import com.zeroone.star.sysconfig.mapper.MenuMapper;
import com.zeroone.star.sysconfig.service.MenuService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;


@Service
public class MenuServiceImpl extends ServiceImpl<MenuMapper, MenuDO> implements MenuService {


    @Autowired
    private MenuMapper menuMapper;

    @Autowired
    private MsMenuMapper msMenuMapper;
    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    @Override
    public String updateMenu(MenuUpdateDTO menuUpdateDTO) {

        // 执行更新
        MenuDO menuDO = msMenuMapper.DTO_DO(menuUpdateDTO);

        int updated = menuMapper.update(menuDO,
                Wrappers.<MenuDO>lambdaUpdate()
                        .eq(MenuDO::getId, menuUpdateDTO.getId()));

        if (updated <= 0) {
            return "修改失败";
        }

        return menuUpdateDTO.getId().toString();
    }

    /**
     * 删除指定菜单(递归去删)
     *
     * @param menuDeleteDTO
     * @return
     */
    @Override
    public String deleteMenu(MenuDeleteDTO menuDeleteDTO) {
        // 1. 获取要删除的本节点ID（目标节点）
        Integer targetId = menuDeleteDTO.getId();
        if (targetId == null) {
            return "删除失败：id不能为空";
        }

        // 2. 递归查询所有子节点ID（以targetId为父id的所有子节点）
        List<Integer> allChildIds = menuMapper.selectAllChildIds(targetId);

        // 3. 关键：将本节点ID加入待删除集合（一起删除）
        List<Integer> idsToDelete = new ArrayList<>();
        idsToDelete.add(targetId); // 加入本节点
        if (allChildIds != null && !allChildIds.isEmpty()) {
            idsToDelete.addAll(allChildIds); // 加入所有子节点
        }
        menuMapper.setRecursionDepth();
        // 4. 批量删除本节点 + 所有子节点
        int deleted = menuMapper.deleteBatchIds(idsToDelete);

        // 5. 返回结果
        if (deleted > 0) {
            return "删除成功：共删除 " + deleted + " 条数据（含本节点）";
        } else {
            return "删除失败：未找到对应数据";
        }
    }

    @Override
    public MenuDetailVO getMenuById(String id) {
        String key = "menu:" + id;
        MenuDetailVO menu = (MenuDetailVO) redisTemplate.opsForValue().get(key);
        if (menu != null) {
            return menu; // 缓存命中
        }
        MenuDO menuDO = menuMapper.selectById(id);
        if (menuDO != null){
            redisTemplate.opsForValue().set(key,msMenuMapper.MenuToDetailVO(menuDO));
        }
        return msMenuMapper.MenuToDetailVO(menuDO);


    }

    @Override
    public String addMenu(MenuAddDTO dto) {
        MenuDO menuDO = msMenuMapper.AddDtoToMenu(dto);
        boolean saved = this.save(menuDO);
        if (!saved) {
            return "FAIL";
        }
        Set<String> keys = redisTemplate.keys("menu:*");
        if (keys != null) {
            redisTemplate.delete(keys);
        }
        return menuDO.getId(); // 返回新增菜单id
    }
}
