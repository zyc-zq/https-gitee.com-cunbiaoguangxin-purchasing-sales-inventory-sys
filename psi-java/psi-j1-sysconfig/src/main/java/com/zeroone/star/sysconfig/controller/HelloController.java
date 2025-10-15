package com.zeroone.star.sysconfig.controller;

import io.swagger.annotations.Api;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/hello")
@Api("hello")
public class HelloController {
    @RequestMapping("/world")
    public String helloWorld() {
        return "hello world";
    }
}
