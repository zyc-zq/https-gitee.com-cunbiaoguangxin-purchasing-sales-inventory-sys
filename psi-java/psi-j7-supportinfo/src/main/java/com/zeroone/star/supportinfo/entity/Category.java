package com.zeroone.star.supportinfo.entity;

import java.io.Serializable;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 商品类别
 * </p>
 *
 * @author null
 * @since 2025-10-23
 */
@Getter
@Setter
public class Category implements Serializable {

    private static final long serialVersionUID = 1L;

    private String id;

    /**
     * 所属类别
     */
    private String pid;

    /**
     * 类别名称
     */
    private String name;

    /**
     * 类别排序
     */
    private Integer sort;

    /**
     * 备注信息
     */
    private String data;


}
