package com.zeroone.star.supportinfo.service;

import com.zeroone.star.project.dto.j7.sysargs.supportinfo.often.MenuDTO;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.often.SaveOftenReqDTO;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.often.SaveOftenRespDTO;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.often.UserOftenDTO;
import com.zeroone.star.project.query.j7.sysargs.supportinfo.often.UserOftenQuery;
import com.zeroone.star.supportinfo.entity.Menu;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * <p>
 * 菜单信息 服务类
 * </p>
 *
 * @author hh
 * @since 2025-10-24
 */
public interface IMenuService extends IService<Menu> {
    /**
     * 获取可设置的常用功能
     *
     * @param userId 用户id
     * @return 可设置的常用功能
     */
    List<MenuDTO> getAvailableOftenMenus(String userId);

    /**
     * 获取已设置的常用功能
     *
     * @param query 查询参数
     * @return 已设置的常用功能
     */
    UserOftenDTO getConfiguredOftenMenus(UserOftenQuery query);

    /**
     * 保存设置
     *
     * @param reqDTO 保存参数
     * @return 保存结果
     */
    SaveOftenRespDTO saveUserOftenMenus(SaveOftenReqDTO reqDTO);
}
