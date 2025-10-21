package com.zeroone.star.basic_information.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * <p>
 * 描述: 组织结构实体
 * </p>
 *
 * @author goldenHour
 * @version 1.0.0
 */
@Data
@TableName("frame")
public class Frame {

    @TableId(value = "id")
    private String id;

    /**
     * 所属ID，即所属组织ID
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
