package com.zeroone.star.project.dto.j7.sysargs.supportinfo.codemanage;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@ApiModel("条码对象")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CodeDTO {
    @ApiModelProperty(value = "条码id",example = "条码id")
    private Integer id;
    @ApiModelProperty(value = "条码名词",example = "条码名称")
    private String name;
    @ApiModelProperty(value = "条码内容",example = "条码内容")
    private String info;
    @ApiModelProperty(value = "条码类型 [0:条形码 | 1:二维码]",example = "条形码")
    private Integer type;
    @ApiModelProperty(value = "备注信息",example = "备注")
    private String data;
}
