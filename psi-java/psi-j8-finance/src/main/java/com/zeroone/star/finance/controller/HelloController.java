package com.zeroone.star.finance.controller;

import io.swagger.annotations.Api;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/hello")
@Api("hello")
public class HelloController {
    @GetMapping("/world")
    public String helloWorld() {
        return "hello world";
    }
}
