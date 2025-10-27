package com.zeroone.star.purchase.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan({
        "com.zeroone.star.project.components.easyexcel",
        "com.zeroone.star.project.components.fastdfs"
})
public class ComponentsInit {
}