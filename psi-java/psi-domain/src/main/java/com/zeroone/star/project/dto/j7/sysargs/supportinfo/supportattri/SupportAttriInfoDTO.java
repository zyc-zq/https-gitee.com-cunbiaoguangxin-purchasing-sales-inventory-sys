package com.zeroone.star.project.dto.j7.sysargs.supportinfo.supportattri;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * <p>
 * 描述：属性内容对象
 * </p>
 *
 * @author yi
 * @version 1.0.0
 */
@Data
@ApiModel("属性内容")
public class SupportAttriInfoDTO {
    @ApiModelProperty(value = "ID", example = "1")
    private String id;
    @ApiModelProperty(value = "所属属性", example = "1")
    private String pid;
    @ApiModelProperty(value = "属性名称", example = "纯白色")
    private String name;
}
