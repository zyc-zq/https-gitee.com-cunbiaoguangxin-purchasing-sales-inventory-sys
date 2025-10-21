package com.zeroone.star.supportinfo.controller;

import com.zeroone.star.project.j7.sysargs.supportinfo.supportattri.SupAttriApis;
import io.swagger.annotations.Api;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 类名：SupAttriController
 * 包名：com.zeroone.star
 * 描述：
 * 作者：hh
 * 创建日期：2025/10/18
 * 版本号：V1.0
 */
@RestController
@RequestMapping("/attribute")
@Api(tags="辅助属性")
public class SupAttriController implements SupAttriApis {
}
