package com.zeroone.star.purchase.DO;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 用户表对应的DO类
 * 映射数据库表：user（用户）
 * @author 斗气化码
 * @date 2025/11/12
 * Version: 1.0
 */
@Data
@TableName("user")
public class UserDO {
    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private String id;

    /**
     * 用户名称
     */
    private String name;

    /**
     * 拼音信息
     */
    private String py;

    /**
     * 手机号码
     */
    private String tel;

    /**
     * 所属组织
     */
    private String frame;

    /**
     * 所属角色
     */
    private String role;

    /**
     * 登陆账号
     */
    private String user;

    /**
     * 登陆密码
     */
    private String pwd;

    /**
     * 用户头像
     */
    private String img;

    /**
     * 秘钥信息
     */
    private String token;

    /**
     * 秘钥时效
     */
    private Integer expire;

    /**
     * 备注信息
     */
    private String data;

    /**
     * 扩展信息
     */
    private String more;

}