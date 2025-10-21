package com.zeroone.star.project.query.j8.report.wss_KazamataNeri;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("商品查询参数")
public class WssQuery {

    @ApiModelProperty(value = "商品名称",example = "刀具")
    private String goodsName;

    @ApiModelProperty(value ="仓库信息",example = "1号仓库")
    private String warehouseName;
}
