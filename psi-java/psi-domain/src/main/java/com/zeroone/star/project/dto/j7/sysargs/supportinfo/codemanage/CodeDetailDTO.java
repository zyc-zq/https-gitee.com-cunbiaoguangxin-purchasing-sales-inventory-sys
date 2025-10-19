package com.zeroone.star.project.dto.j7.sysargs.supportinfo.codemanage;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 类名：CodeDetailDTO
 * 包名：com.zeroone.star.project.vo.j7.sysargs.supportinfo.codemanage
 * 描述：条码详情响应数据对象
 * 作者：star
 * 创建日期：2025/10/18
 * 版本号：V1.0
 */
@Data
@ApiModel("条码详情响应数据对象")
public class CodeDetailDTO {
    @ApiModelProperty(value = "条码ID")
    private String id;

    @ApiModelProperty(value = "条码名称")
    private String name;

    @ApiModelProperty(value = "条码描述")
    private String info;

    @ApiModelProperty(value = "条码类型", notes = "1:二维码, 2:条形码")
    private Integer type;

    @ApiModelProperty(value = "条码内容数据")
    private String data;
}