package com.zeroone.star.supportinfo.controller;

import com.zeroone.star.project.j7.sysargs.supportinfo.attachment.AttachApis;
import io.swagger.annotations.Api;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
}
