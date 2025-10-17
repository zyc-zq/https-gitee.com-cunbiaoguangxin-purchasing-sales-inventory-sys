package com.zeroone.star.homepage.controller;

import com.zeroone.star.project.j1.homepage.HomepageApis;
import io.swagger.annotations.Api;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/homepage")
@Api("首页")
public class HomepageController implements HomepageApis {
}
