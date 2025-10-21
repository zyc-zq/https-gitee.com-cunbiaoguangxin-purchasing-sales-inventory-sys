package com.zeroone.star.moneytransfer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * <p>
 * 描述：程序启动入口
 * </p>
 * <p>版权：&copy;01星球</p>
 * <p>地址：01星球总部</p>
 * @author 阿伟学长
 * @version 1.0.0
 */
//psi-j7-supportinfo
@EnableDiscoveryClient
@SpringBootApplication
@EnableFeignClients
public class MoneytransferApplication {

    public static void main(String[] args) {
        SpringApplication.run(MoneytransferApplication.class, args);
    }

}
