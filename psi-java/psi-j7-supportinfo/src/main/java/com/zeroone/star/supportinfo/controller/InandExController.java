package com.zeroone.star.supportinfo.controller;

import com.zeroone.star.project.j7.sysargs.supportinfo.inandexpend.InandExApis;
import io.swagger.annotations.Api;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 类名：InandExController
 * 包名：com.zeroone.star
 * 描述：
 * 作者：hh
 * 创建日期：2025/10/18
 * 版本号：V1.0
 */
@RestController
@RequestMapping("/iet")
@Api(tags="收支类别")
public class InandExController implements InandExApis {
}
