package com.zeroone.star;

import io.github.bluemiaomiao.autoconfiguration.FastdfsAutoConfiguration;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.data.redis.RedisAutoConfiguration;
import org.springframework.boot.autoconfigure.data.redis.RedisRepositoriesAutoConfiguration;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;

/**
*来自ailudick的说明
*@author ailudick
*@data 2025/10/21
*/

@SpringBootApplication

public class SupportInfoApplication {
    public static void main(String[] args) {
        SpringApplication.run(SupportInfoApplication.class, args);
    }
}
