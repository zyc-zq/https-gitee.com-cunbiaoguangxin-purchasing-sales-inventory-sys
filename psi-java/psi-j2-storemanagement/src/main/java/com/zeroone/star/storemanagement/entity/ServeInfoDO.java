package com.zeroone.star.storemanagement.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("serve_info")
public class ServeInfoDO {

    @TableId(value = "id",type = IdType.AUTO)
    private String id;

    private String pid;

    private String type;

    private String cls;

    private String info;

    private LocalDateTime time;

    private BigDecimal price;

    private BigDecimal nums;
}
