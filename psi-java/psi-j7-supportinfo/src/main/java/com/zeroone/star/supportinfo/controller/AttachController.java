package com.zeroone.star.supportinfo.controller;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.attachment.AttachmentDTO;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.attachment.UpdateDTO;
import com.zeroone.star.project.j7.sysargs.supportinfo.attachment.AttachApis;
import com.zeroone.star.project.query.j7.sysargs.supportinfo.attachment.AttachmentQuery;
import com.zeroone.star.project.query.j7.sysargs.supportinfo.attachment.DeleteQuery;
import com.zeroone.star.project.query.j7.sysargs.supportinfo.attachment.UpdateQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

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

    @PostMapping("/upload")
    @ApiOperation("上传附件")
    public JsonVO<String> uploadAttachment(MultipartFile file){
        return null;
    }

    /**
     * 删除附件
     */
    @DeleteMapping("/delete")
    @ApiOperation("删除附件")
    @Override
    public JsonVO<String> deleteAttachment(@ApiParam(value = "附件id",example = "1") String id) {
       return  null;
    }

    /**
     * 修改附件
     */
    @PutMapping("/update")
    @ApiOperation("更改附件")
    @Override
    public JsonVO<String> updateAttachment(UpdateQuery query, @RequestBody UpdateDTO updateDTO) {
       return null;
    }


}
