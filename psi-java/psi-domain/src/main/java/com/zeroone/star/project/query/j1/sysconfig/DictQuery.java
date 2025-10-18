package com.zeroone.star.project.query.j1.sysconfig;

import com.zeroone.star.project.query.PageQuery;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 描述：字典查询数据对象
 * </p>
 * @author fish
 * @version 1.0.0
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ApiModel("字典查询对象")
public class DictQuery extends PageQuery {

    @ApiModelProperty(value = "字典类型名称", example = "文件存储方式")
    String type_name;

    @ApiModelProperty(value = "字典名称", example = "fastdfs")
    String name;

    @ApiModelProperty(value = "字典值", example = "10001")
    String value;

}
