package com.zeroone.star.project.dto.j3.capital;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Map;

/**
 * @Author: 小王
 * @description: 核销单参数列表
 * @create: 2025-10-19
 * @Version: 1.0
 **/
@Data
@ApiModel("核销单参数列表")
public class VerificationSheetBillInfoDTO {

    @ApiModelProperty(value = "id",example = "1")
    private String id;

    @ApiModelProperty(value = "所属ID",example = "1")
    private String pid;

    @ApiModelProperty(value = "关联单据")
    private String source;

    @ApiModelProperty(value = "核销类型")
    private String bill;

    @ApiModelProperty(value = "单据类型")
    private String  mold;

    @ApiModelProperty(value = "核销金额")
    private Double money;

    @ApiModelProperty(value = "源单详细数据")
    private Object sourceData;

    @ApiModelProperty(value = "扩展信息")
    private Map<String, Object> extension;
}