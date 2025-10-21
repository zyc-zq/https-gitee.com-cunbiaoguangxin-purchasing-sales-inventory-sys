package com.zeroone.star.project.entity.j7.sysargs.supportinfo;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

/**
 * 来自昭熙的说明
 *
 * @author 昭熙
 * @data 2025/10/21
 */
@Data
@Setter
@Getter
public class Attribute {
    /** 主键ID（UUID生成） */
    private String id;
    /** 属性名称（如“颜色”） */
    private String name;
    /** 属性排序（如1） */
    private Integer sort;
    /** 备注信息（如“服饰颜色”） */
    private String data;
}
