package com.zeroone.star.project.vo.j6.basic_information.supplier_management;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * 导入结果VO
 */
@Data
@ApiModel("导入结果")
public class ImportResultVO {
    @ApiModelProperty(value = "导入总记录数")
    private Integer totalCount;

    @ApiModelProperty(value = "成功导入数量")
    private Integer successCount;

    @ApiModelProperty(value = "导入失败数量")
    private Integer failCount;

    @ApiModelProperty(value = "失败原因列表")
    private List<String> errorMessages;

    @ApiModelProperty(value = "导入结果文件下载地址（包含失败详情）")
    private String resultFileUrl;
}