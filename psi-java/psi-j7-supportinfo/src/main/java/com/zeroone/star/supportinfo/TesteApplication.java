package com.zeroone.star.supportinfo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * 类名：TestApplication
 * 包名：com.zeroone.star.supportinfo
 * 描述：
 * 作者：hh
 * 创建日期：2025/10/21
 * 版本号：V1.0
 */
@EnableDiscoveryClient
@SpringBootApplication
@EnableFeignClients
public class TesteApplication {

    public static void main(String[] args) {
        SpringApplication.run(TesteApplication.class, args);
    }

}
