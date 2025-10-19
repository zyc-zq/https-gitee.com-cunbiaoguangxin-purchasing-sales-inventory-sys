package com.zeroone.star.project.query.j7.sysargs.supportinfo.codemanage;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 类名：CodeDetailQuery
 * 包名：com.zeroone.star.project.query.j7.sysargs.supportinfo.codemanage
 * 描述：
 * 作者：star
 * 创建日期：2025/10/18
 * 版本号：V1.0
 */
@Data
@ApiModel("条码详情")
public class CodeDetailQuery {
    @ApiModelProperty(value = "条码ID", required = true, example = "1")
    private String id;
}