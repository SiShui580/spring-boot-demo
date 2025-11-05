package com.xkcoding.zookeeper.config;

import org.apache.curator.test.TestingServer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.io.IOException;

/**
 * <p>
 * 嵌入式 Zookeeper 服务器配置
 * </p>
 *
 * @author yangkai.shen
 * @date Created in 2018-12-27 14:45
 */
@Configuration
@Profile("dev")
public class EmbeddedZooKeeperConfig {
    /**
     * 嵌入式 Zookeeper 服务器
     *
     * @return TestingServer
     * @throws Exception 异常
     */
    @Bean(initMethod = "start", destroyMethod = "stop")
    public TestingServer testingServer() throws Exception {
        // 使用指定端口启动嵌入式 Zookeeper 服务器
        return new TestingServer(2181);
    }
}