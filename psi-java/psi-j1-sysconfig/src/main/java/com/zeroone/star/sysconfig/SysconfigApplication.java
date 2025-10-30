package com.zeroone.star.sysconfig;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

/**
 * <p>
 * 描述：程序启动入口
 * </p>
 * <p>版权：&copy;01星球</p>
 * <p>地址：01星球总部</p>
 * @author 阿伟学长
 * @version 1.0.0
 */
@SpringBootApplication
@ComponentScan(basePackages = {
        "com.zeroone.star.sysconfig",  // 原有主类包
        "com.zeroone.star.project.components.fastdfs"  // 新增 FastDfsClientComponent 所在的包
})
public class SysconfigApplication {

    public static void main(String[] args) {
        SpringApplication.run(SysconfigApplication.class, args);
    }

}
