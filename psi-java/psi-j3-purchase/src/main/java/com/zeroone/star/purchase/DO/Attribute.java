package com.zeroone.star.purchase.DO;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.NotBlank;

/**
 * @Author: a
 * @CreateTime: 2025-10-25
 * @Description: 属性实体类
 * @Version: 1.0
 */
@Getter
@Setter
@TableName("attribute")
public class Attribute {

    @TableId(value = "id", type = IdType.AUTO)
    @NotBlank(message = "属性id不能为空")
    private Integer id;
    /**
     * 属性名称
     */
    @NotBlank(message = "属性名称不能为空")
    private String name;

    /**
     * 属性排序
     */
    @NotBlank(message = "属性排序不能为空")
    private String sort;

    /**
     * 备注信息
     */
    private String data;
}
