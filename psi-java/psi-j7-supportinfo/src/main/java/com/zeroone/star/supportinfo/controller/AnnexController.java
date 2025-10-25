package com.zeroone.star.supportinfo.controller;



import com.zeroone.star.project.dto.j7.sysargs.supportinfo.attachment.AnnexDTO;
import com.zeroone.star.project.dto.j7.sysargs.supportinfo.attachment.UpdateDTO;
import com.zeroone.star.project.query.j7.sysargs.supportinfo.attachment.UpdateQuery;
import com.zeroone.star.supportinfo.service.IAnnexService;
import com.zeroone.star.project.components.fastdfs.FastDfsClientComponent;
import com.zeroone.star.project.components.fastdfs.FastDfsFileInfo;
import com.zeroone.star.project.dto.PageDTO;

import com.zeroone.star.project.j7.sysargs.supportinfo.attachment.AttachApis;
import com.zeroone.star.project.query.j7.sysargs.supportinfo.attachment.AnnexQuery;
import com.zeroone.star.project.vo.JsonVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiOperation;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;

/**
 * 类名：AnnexController

 * <p>
 * 附件 前端控制器
 * </p>
 *
 * @author kai
 * @since 2025-10-23
 */
@RestController
@RequestMapping("/attachment")
@Api(tags="附件管理")
public class AnnexController implements AttachApis {

    @Resource
    private IAnnexService annexService;
    @Resource
    private FastDfsClientComponent dfs;

    @Value("${fastdfs.nginx-servers}")
    private String fileServerUrl;

    @GetMapping("/list")
    @ApiModelProperty(value = "分页条件查询附件列表")
    @Override
    public JsonVO<PageDTO<AnnexDTO>> listByPage(AnnexQuery query) {
        return JsonVO.success(annexService.listByPage(query));
    }

    @ApiOperation("删除附件" )
    @DeleteMapping
    @Override
    public JsonVO<String> deleteAttachment(String id) {
        return null;
    }

    @ApiOperation("更新附件")
    @PutMapping
    @Override
    public JsonVO<String> updateAttachment(UpdateQuery query, UpdateDTO updateDTO) {
        return null;
    }

    @SneakyThrows
    @PostMapping("/add")
    @ApiModelProperty(value = "上传附件")
    @Override
    public JsonVO<String> uploadAttachment(MultipartFile file) {
//        获取文件后缀名
        String filename = file.getOriginalFilename();
        assert filename != null;
        String extName = filename.substring(filename.lastIndexOf(".")+1);
        //上传文件
        FastDfsFileInfo info = dfs.uploadFile(file.getBytes(), extName);
        if(info!=null){
            annexService.saveAttachment(file,info,fileServerUrl);
            return JsonVO.success(dfs.fetchUrl(info,fileServerUrl,true));
        }
        return JsonVO.fail("上传失败");

    }

}

