package com.zeroone.star.reportmanagement.entity.salesreport;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.Setter;

/**
 * 用户
 * @author rainsilent
 * @date 2025/10/22
 */
@Getter
@Setter
@TableName("is_user")
public class UserDO {
    /**
     * 唯一id
     */
    @TableId(value = "id")
    private String id;
    /**
     * 用户名称
     */
    @TableId(value = "name")
    private String name;
    /**
     * 拼音信息
     */
    @TableId(value = "py")
    private String py;
    /**
     * 手机号码
     */
    @TableId(value = "tel")
    private String tel;
    /**
     * 所属组织
     */
    @TableId(value = "frame")
    private String frame;
    /**
     * 所属角色
     */
    @TableId(value = "name")
    private String role;
    /**
     * 登陆账号
     */
    @TableId(value = "user")
    private String user;
    /**
     * 登陆密码
     */
    @TableId(value = "pwd")
    private String pwd;
    /**
     * 用户头像
     */
    @TableId(value = "img")
    private String img;
    /**
     * token
     */
    @TableId(value = "密钥信息")
    private String token;
    /**
     * 密钥时效
     */
    @TableId(value = "expire")
    private Integer expire;
    /**
     * 备注信息
     */
    @TableId(value = "data")
    private String data;
    /**
     * 拓展信息
     */
    @TableId(value = "拓展信息")
    private String more;
}
