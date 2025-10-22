package com.zeroone.star.project.dto.j7.sysargs.supportinfo.attachment;

import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;

/**
 * 类名：DeleteDTO
 * 包名：com.zeroone.star.project.dto.j7.sysargs.supportinfo.attachment
 * 描述：
 * 作者：hh
 * 创建日期：2025/10/22
 * 版本号：V1.0
 */
@Data
@NoArgsConstructor
@AllArgsConstructor

public class DeleteDTO {

    /**
     * 附件唯一标识
     */
    @NotNull(message = "附件ID不能为空")
    @ApiModelProperty(value = "附件唯一标识", example = "123123")
    protected String id;

}
