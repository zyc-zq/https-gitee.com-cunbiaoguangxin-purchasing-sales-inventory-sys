package com.zeroone.star.sysconfig.controller;

import com.zeroone.star.project.j1.sysconfig.MenuManagerApis;
import io.swagger.annotations.Api;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/menu-manager")
@Api("菜单管理")
public class MenuManagerController implements MenuManagerApis {
}
