package com.zeroone.star.project.dto.j1.homepage;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
@ApiModel(description = "首页-数据概览-库存数据的统计信息项")
public class WareHouseRoomDataDto {
    /**
    仓库名
     */
    @ApiModelProperty("仓库名")
    String wareHouseName;
    /**
    仓库所有商品库存数量总和
     */
    @ApiModelProperty("该仓库所有商品库存数量总和")
    Long room;
}
