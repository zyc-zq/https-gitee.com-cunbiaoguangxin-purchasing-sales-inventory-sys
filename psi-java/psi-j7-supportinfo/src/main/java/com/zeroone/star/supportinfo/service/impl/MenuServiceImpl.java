package com.zeroone.star.supportinfo.service.impl;

import com.zeroone.star.project.dto.j7.sysargs.supportinfo.often.MenuDTO;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.often.SaveOftenReqDTO;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.often.SaveOftenRespDTO;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.often.UserOftenDTO;
import com.zeroone.star.project.query.j7.sysargs.supportinfo.often.UserOftenQuery;
import com.zeroone.star.supportinfo.entity.Menu;
import com.zeroone.star.supportinfo.mapper.MenuMapper;
import com.zeroone.star.supportinfo.service.IMenuService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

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

    @Override
    public List<MenuDTO> getAvailableOftenMenus(String userId) {
        return Collections.emptyList();
    }

    @Override
    public UserOftenDTO getConfiguredOftenMenus(UserOftenQuery query) {
        return null;
    }

    @Override
    public SaveOftenRespDTO saveUserOftenMenus(SaveOftenReqDTO reqDTO) {
        return null;
    }
}
