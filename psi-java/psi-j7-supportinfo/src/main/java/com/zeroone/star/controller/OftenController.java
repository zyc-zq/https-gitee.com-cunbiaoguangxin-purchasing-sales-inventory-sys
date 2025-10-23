package com.zeroone.star.controller;

import com.zeroone.star.project.j7.sysargs.supportinfo.often.OftenApis;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiModel;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 类名：OftenController
 * 包名：com.zeroone.star
 * 描述：
 * 作者：hh
 * 创建日期：2025/10/18
 * 版本号：V1.0
 */
@RestController
@RequestMapping("/often")
@Api(tags = "常用功能")
public class OftenController implements OftenApis {
}
