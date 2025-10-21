package com.zeroone.star.project.dto.j7.sysargs.supportinfo.attachment;

import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiOperation;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@ApiOperation("附件信息")
public class AttachmentDTO {
    @ApiModelProperty(value = "附件ID")
    private Long id;
    @ApiModelProperty(value = "文件名")
    private String fileName;
    @ApiModelProperty(value = "文件类型")
    private String fileType;
    @ApiModelProperty(value = "文件大小")
    private Long fileSize;
    @ApiModelProperty(value = "文件存储地址")
    private String fileUrl;
    @ApiModelProperty(value = "文件存储组名")
    private String groupName;
    @ApiModelProperty(value = "上传用户名")
    private String uploadUser;
    @ApiModelProperty(value = "上传时间")
    private LocalDateTime uploadTime;
    @ApiModelProperty(value = "备注")
    private String remark;
}
