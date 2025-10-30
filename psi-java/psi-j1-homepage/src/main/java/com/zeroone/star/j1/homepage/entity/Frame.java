package com.zeroone.star.j1.homepage.entity;

import java.io.Serializable;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 组织机构
 * </p>
 *
 * @author heavydrink
 * @since 2025-10-30
 */
@Getter
@Setter
public class Frame implements Serializable {

    private static final long serialVersionUID = 1L;

    private String id;

    /**
     * 所属ID
     */
    private String pid;

    /**
     * 组织名称
     */
    private String name;

    /**
     * 组织排序
     */
    private Integer sort;

    /**
     * 备注信息
     */
    private String data;


}
