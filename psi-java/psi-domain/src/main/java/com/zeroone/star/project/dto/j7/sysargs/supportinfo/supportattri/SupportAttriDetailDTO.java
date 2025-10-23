package com.zeroone.star.project.dto.j7.sysargs.supportinfo.supportattri;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * <p>
 * 描述: 辅助属性详情数据对象
 * </p>
 * @author yi
 * @version 1.0.0
 */
@Data
@ApiModel("辅助属性详情数据")
public class SupportAttriDetailDTO extends SupportAttriDTO {
    @ApiModelProperty(value = "属性内容", example = "{name : \"炭灰色\"}")
    List<SupportAttriInfoDTO> content;
}
