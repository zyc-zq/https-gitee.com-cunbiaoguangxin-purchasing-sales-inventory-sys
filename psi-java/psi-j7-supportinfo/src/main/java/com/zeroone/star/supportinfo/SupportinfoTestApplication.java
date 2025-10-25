package com.zeroone.star.supportinfo;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.boot.autoconfigure.jdbc.DataSourceTransactionManagerAutoConfiguration;


/**
 * <p>
 * 描述：服务器启动入口
 * </p>
 * @author star
 * @version 1.0.0
 */
//如果我不小心把这个推送上去了 别管exclude:圣魔
@SpringBootApplication(
        exclude = {
                DataSourceAutoConfiguration.class, // 排除数据源自动配置
                DataSourceTransactionManagerAutoConfiguration.class // 排除数据源事务管理器自动配置
        }
)

public class SupportinfoTestApplication {
    public static void main(String[] args) {
        SpringApplication.run(SupportinfoTestApplication.class, args);
    }

}