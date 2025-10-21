package com.zeroone.star;

import com.zeroone.star.project.components.fastdfs.FastDfsClientComponent;
import com.zeroone.star.project.components.fastdfs.FastDfsFileInfo;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.attachment.AttachmentDTO;
import com.zeroone.star.project.j7.sysargs.supportinfo.attachment.AttachApis;
import com.zeroone.star.project.query.j7.sysargs.supportinfo.attachment.AttachmentQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;

/**
 * 类名：AttachController
 * 包名：com.zeroone.star
 * 描述：附件接口
 * 作者：hh
 * 创建日期：2025/10/18
 * 版本号：V1.0
 */
@RestController
@RequestMapping("/attachment")
@Api(tags="附件管理")
public class AttachController implements AttachApis {
  
    @GetMapping("/list")
    @ApiOperation("分页条件查询附件列表")
    public JsonVO<PageDTO<AttachmentDTO>> listByPage(AttachmentQuery query) {
        return null;
    }


    @SneakyThrows
    @PostMapping("/upload")
    @ApiOperation("上传附件")
    public JsonVO<String> uploadAttachment(MultipartFile file){
      return null;
    }
}
