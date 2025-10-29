package com.zeroone.star.login.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.zeroone.star.project.vo.login.MenuTreeVO;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 菜单
 * </p>
 * @author 阿伟
 */
@Getter
@Setter
public class Menu implements Serializable {

    /**
     * 菜单编号
     */
    private String id;

    /**
     * 所属菜单id(父节点)
     */
    private String pid;
    /**
     * 菜单名
     */
    private String name;

    /**
     * 菜单标识
     */
    private String key;

    /**
     * 菜单模式[0:标签模式|1:新页模式]
     */
    private Integer model;

    /**
     * 菜单类型[0:独立菜单|1:附属菜单]
     */
    private Integer type;

    /**
     * 菜单地址
     */
    private String resource;

    /**
     * 菜单排序
     */
    private Integer sort;
    /**
     * 菜单图标
     */
    private String ico;
    /**
     * 权限标识
     */
    private String root;
    /**
     * 备注信息
     */
    private String data;
    /**
     * 节点包含的子节点
     */
    private List<MenuTreeVO> children = new ArrayList<>();

}
