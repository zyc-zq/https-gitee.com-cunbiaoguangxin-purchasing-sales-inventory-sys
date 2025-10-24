package com.zeroone.star.supportinfo.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.io.Serializable;

/**
 * 商品类别实体类
 * 对应数据库表：category
 */
@Data
@TableName("category")
public class Category implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID（整数类型）
     */
    @TableId(type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 所属类别（父ID，整数类型）
     */
    private String pid;

    /**
     * 类别名称
     */
    private String name;

    /**
     * 类别排序
     */
    private Integer sort = 0;

    /**
     * 备注信息
     */
    private String data;

}