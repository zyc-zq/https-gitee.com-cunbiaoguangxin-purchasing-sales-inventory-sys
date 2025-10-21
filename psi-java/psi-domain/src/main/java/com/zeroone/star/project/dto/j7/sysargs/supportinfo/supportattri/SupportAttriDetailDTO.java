package com.zeroone.star.project.dto.j7.sysargs.supportinfo.supportattri;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * 类名：SupportAttriDetailDTO
 * 包名：com.zeroone.star.project.dto.j7.sysargs.supportinfo.supportattri
 * 描述：
 * 作者：hh
 * 创建日期：2025/10/22
 * 版本号：V1.0
 */
@Data
@ApiModel("辅助属性详情数据")
public class SupportAttriDetailDTO extends SupportAttriDTO {
    @ApiModelProperty(name = "属性内容", example = "{name : \"炭灰色\"}")
    List<SupportAttriInfoDTO> content;
}
