package com.zeroone.star.project.dto.j7.sysargs.supportinfo.supportattri;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 辅助属性详情对象
 *
 * @author ailudick
 * @data 2025/10/21
 */

@Data
@ApiModel("辅助属性详情对象")
public class UpdateAttributeDTO extends AddAttributeDTO {

    @ApiModelProperty(value="id",example="1")
    private  String id;
}
