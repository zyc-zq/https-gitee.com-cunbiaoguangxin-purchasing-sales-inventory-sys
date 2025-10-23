package com.zeroone.star.supportinfo.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 商品类别
 * </p>
 *
 * @author hh
 * @since 2025-10-24
 */
@Getter
@Setter
@TableName("category")
public class Category implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId("id")
    private String id;

    /**
     * 所属类别
     */
    @TableField("pid")
    private String pid;

    /**
     * 类别名称
     */
    @TableField("name")
    private String name;

    /**
     * 类别排序
     */
    @TableField("sort")
    private Integer sort;

    /**
     * 备注信息
     */
    @TableField("data")
    private String data;


}
