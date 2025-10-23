package com.zeroone.star.reportmanagement.entity.salesreport;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.Setter;

/**
 * 仓库
 * @author rainsilent
 * @date 2025/10/22
 */
@Getter
@Setter
@TableName("is_warehouse")
public class WarehouseDO {
    /**
     * 唯一id
     */
    @TableId(value = "id")
    private String id;
    /**
     * 仓库名称
     */
    @TableId(value = "name")
    private String name;
    /**
     * 仓库编号
     */
    @TableId(value = "number")
    private String number;
    /**
     * 所属组织
     */
    @TableId(value = "frame")
    private String frame;
    /**
     * 联系人员
     */
    @TableId(value = "contacts")
    private String contacts;
    /**
     * 联系电话
     */
    @TableId(value = "tel")
    private String tel;
    /**
     * 仓库地址
     */
    @TableId(value = "add")
    private String add;
    /**
     * 备注信息
     */
    @TableId(value = "data")
    private String data;
}
