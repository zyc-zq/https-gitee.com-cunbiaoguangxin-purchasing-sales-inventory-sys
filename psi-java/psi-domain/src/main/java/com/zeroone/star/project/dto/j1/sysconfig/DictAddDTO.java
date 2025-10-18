package com.zeroone.star.project.dto.j1.sysconfig;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;


/**
 * <p>
 * 描述：字典增加数据对象
 * </p>
 * @author zhao0527
 * @version 1.0.0
 */
@Data
@ApiModel("字典增加数据对象")
public class DictAddDTO {
    @ApiModelProperty(value = "字典类型名称", example = "文件存储方式", required = true)
    @NotBlank(message = "字典类型名称不能为空")
    String type_name;

    @ApiModelProperty(value = "字典名称", example = "fastdfs", required = true)
    @NotBlank(message = "字典名称不能为空")
    String name;

    @ApiModelProperty(value = "字典值", example = "10001", required = true)
    @NotBlank(message = "值不能为空")
    String value;

    @ApiModelProperty(value = "描述", example = " ")
    String remark;



}
