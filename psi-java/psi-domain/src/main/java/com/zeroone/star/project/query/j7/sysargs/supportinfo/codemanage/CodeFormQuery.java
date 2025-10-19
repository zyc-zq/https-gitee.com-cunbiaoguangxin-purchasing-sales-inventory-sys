package com.zeroone.star.project.query.j7.sysargs.supportinfo.codemanage;

import com.zeroone.star.project.query.PageQuery;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 类名：CodeFormQuery
 * 包名：com.zeroone.star.project.query.j7.sysargs.supportinfo.codemanage
 * 描述：
 * 作者：hh
 * 创建日期：2025/10/18
 * 版本号：V1.0
 */
@Data
@ApiModel("条码列表")
public class CodeFormQuery extends PageQuery {
    @ApiModelProperty(value = "条码名称", example = "测试条码")
    private String name;

    @ApiModelProperty(value = "条码描述", example = "测试描述")
    private String info;

    @ApiModelProperty(value = "条码类型", example = "1", allowableValues = "1,2")
    private Integer type;
}