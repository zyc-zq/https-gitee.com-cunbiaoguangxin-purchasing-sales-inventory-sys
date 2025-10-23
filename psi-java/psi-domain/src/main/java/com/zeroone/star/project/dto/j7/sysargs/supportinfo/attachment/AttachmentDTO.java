package com.zeroone.star.project.dto.j7.sysargs.supportinfo.attachment;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiOperation;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Data
@ApiModel("附件信息")
public class AttachmentDTO {
    @NotNull(message = "id不能为空")
    @ApiModelProperty(value = "附件ID", example = "1001")
    private Long id;

    @ApiModelProperty(value = "文件名", example = "20251021.docx")
    private String fileName;

    @ApiModelProperty(value = "文件类型", example = "docx")
    private String fileType;

    @ApiModelProperty(value = "文件大小", example = "102400")
    private Long fileSize;

    @ApiModelProperty(value = "文件存储地址", example = "/upload/files/202510/1001.docx")
    private String fileUrl;

    @ApiModelProperty(value = "文件存储组名", example = "202510_files")
    private String groupName;

    @ApiModelProperty(value = "上传用户名", example = "xx")
    private String uploadUser;

    @ApiModelProperty(value = "上传时间", example = "2025-10-21")
    private LocalDateTime uploadTime;

    @ApiModelProperty(value = "备注", example = "信息")
    private String remark;
}
