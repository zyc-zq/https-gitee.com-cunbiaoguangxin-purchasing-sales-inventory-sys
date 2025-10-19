package com.zeroone.star.reportmanagement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * @author yu
 * @date 2025/10/18
 */
@EnableDiscoveryClient
@SpringBootApplication
public class ReportManagementApplication {

    public static void main(String[] args) {
        SpringApplication.run(ReportManagementApplication.class, args);
    }
}
