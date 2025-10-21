package com.zeroone.star.project.j7.sysargs.supportinfo.attachment;


import com.zeroone.star.project.components.fastdfs.FastDfsFileInfo;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.attachment.AttachmentDTO;
import com.zeroone.star.project.query.j7.sysargs.supportinfo.attachment.AttachmentQuery;
import com.zeroone.star.project.vo.JsonVO;
import org.springframework.web.multipart.MultipartFile;


/**
 * 类名：AttachApis
 * 包名：com.zeroone.star.project.j7.sysargs.supportinfo.attachment
 * 描述：附件管理接口
 * 作者：hh
 * 创建日期：2025/10/18
 * 版本号：V1.0
 */

public interface AttachApis {

    JsonVO<PageDTO<AttachmentDTO>> listByPage(AttachmentQuery query);

    void saveAttachment(MultipartFile file, FastDfsFileInfo info, String fileServerUrl);

}
