package com.zeroone.star.sysconfig.controller;

import com.zeroone.star.project.j1.sysconfig.DictionaryManagerApis;
import io.swagger.annotations.Api;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/dictionary-manager")
@Api("字典管理")
public class DictionaryManagerController implements DictionaryManagerApis {
}
