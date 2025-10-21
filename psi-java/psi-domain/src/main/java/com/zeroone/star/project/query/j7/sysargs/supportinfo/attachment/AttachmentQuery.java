package com.zeroone.star.project.query.j7.sysargs.supportinfo.attachment;

import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiOperation;
import lombok.Data;

@Data
@ApiOperation("附件查询参数")
public class AttachmentQuery {
    @ApiModelProperty(value = "文件名")
    private String fileName;
    @ApiModelProperty(value = "文件类型")
    private String fileType;
    @ApiModelProperty(value = "用户名")
    private String uploadUser;
    @ApiModelProperty(value = "当前页码")
    private Long pageIndex=1L;
    @ApiModelProperty(value = "每页显示最大数据条数")
    private Long pageSize=10L;
}
