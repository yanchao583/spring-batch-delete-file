package com.yc.spring.boot.bctch.config;

import com.yc.spring.boot.bctch.rest.FileResource;
import org.springframework.stereotype.Component;
import org.glassfish.jersey.server.ResourceConfig;
/**
 * @author yanchao
 * @date 2025/11/3 00:21
 */

@Component
public class JerseyConfig extends ResourceConfig {

    public JerseyConfig() {
        register(FileResource.class);
        // 注册其他资源类
    }
}