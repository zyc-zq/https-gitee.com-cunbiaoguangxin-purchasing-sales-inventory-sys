package com.zeroone.star.project.query.j7.sysargs.supportinfo.attachment;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiOperation;
import lombok.Data;


@Data
@ApiModel("附件查询参数")
public class AttachmentQuery {
    @ApiModelProperty(value = "文件名", example = "20251021.xlsx")
    private String fileName;

    @ApiModelProperty(value = "文件类型", example = "pdf")
    private String fileType;

    @ApiModelProperty(value = "用户名", example = "lisi")
    private String uploadUser;

    @ApiModelProperty(value = "当前页码", example = "1")
    private Long pageIndex = 1L;

    @ApiModelProperty(value = "每页显示最大数据条数", example = "10")
    private Long pageSize = 10L;
}
