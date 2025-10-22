package com.zeroone.star.project.dto.j7.sysargs.supportinfo.codemanage;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@ApiModel("条码")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CodeTO {
    @ApiModelProperty("条码id")
    private Integer id;
    @ApiModelProperty("条码名词")
    private String name;
    @ApiModelProperty("条码内容")
    private String info;
    @ApiModelProperty("条码类型 [0:条形码 | 1:二维码]")
    private Integer type;
    @ApiModelProperty("备注信息")
    private String data;
}
