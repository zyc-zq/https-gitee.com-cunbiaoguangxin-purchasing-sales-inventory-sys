package com.zeroone.star.storemanagement.entity;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class RoomDO {

    private int id;

    private int warehouse;

    private int goods;

    private String attr;

    private BigDecimal nums;
}
