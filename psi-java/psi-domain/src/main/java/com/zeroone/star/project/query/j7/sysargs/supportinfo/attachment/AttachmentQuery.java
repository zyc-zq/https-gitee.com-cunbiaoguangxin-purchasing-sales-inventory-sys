package com.zeroone.star.project.query.j7.sysargs.supportinfo.attachment;

import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiOperation;
import lombok.Data;

@Data
@ApiOperation("附件查询参数")
public class AttachmentQuery {
    @ApiModelProperty(value = "文件名")
    private String name;
    @ApiModelProperty(value = "文件类型,对应字典表value")
    private String fileType;
    @ApiModelProperty(value = "文件存储方式,对应字典表value")
    private String saveType;
    @ApiModelProperty(value = "文件存储路径:不要包含服务器域名和端口")
    private String savePath;
    @ApiModelProperty(value = "文件状态,0未使用，1使用中")
    private Integer status;
    @ApiModelProperty(value = "当前页码")
    private Long pageIndex=1L;
    @ApiModelProperty(value = "每页显示最大数据条数")
    private Long pageSize=10L;
}
