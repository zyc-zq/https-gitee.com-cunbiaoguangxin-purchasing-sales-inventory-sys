package com.zeroone.star.supportinfo.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

/**
 * <p>
 * 附件
 * </p>
 *
 * @author kai
 * @since 2025-10-23
 */
@Getter
@Setter
@Data
public class Annex implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 唯一标识
     */
    @TableId(value = "id", type = IdType.ASSIGN_UUID)
    private String id;

    /**
     * 文件名称
     */
    private String name;

    /**
     * 文件类型，值对应字典表value
     */
    private String fileType;

    /**
     * 文件存储方式，值对应字典表value
     */
    private String saveType;

    /**
     * 文件存储路径，不要将服务器域名和端口存储到数据库
     */
    private String savePath;

    /**
     * 备注
     */
    private String remark;

    /**
     * 数据状态 0 未使用 1使用中
     */
    private Integer status;


}
