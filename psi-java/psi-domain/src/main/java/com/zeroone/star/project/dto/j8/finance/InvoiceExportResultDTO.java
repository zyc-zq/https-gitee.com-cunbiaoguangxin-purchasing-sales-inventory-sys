package com.zeroone.star.project.dto.j8.finance;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Api("导入购销发票的数据返回的对象")
public class InvoiceExportResultDTO {
    @ApiModelProperty(value = "存储的文件名",example = "abc.excel")
    private String fileName;

    @ApiModelProperty(value = "文件保存路径",example = "D://")
    private String filePath;

    @ApiModelProperty(value = "导出记录数",example = "12")
    private long recordCount;

    @ApiModelProperty(value = "导出的信息描述",example = "导出的数据非常顺利")
    private String message;
}
