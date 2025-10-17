package com.zeroone.star.sysconfig.controller;

import com.zeroone.star.project.j1.sysconfig.ImportTemplateApis;
import io.swagger.annotations.Api;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/importTemplate")
@Api("导入模板")
public class ImportTemplateController implements ImportTemplateApis {
}
