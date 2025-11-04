package com.zeroone.star.storemanagement.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;

@Data
@TableName("room")
public class RoomDO {

    private int id;

    private int warehouse;

    private int goods;

    private String attr;

    private BigDecimal nums;
}
