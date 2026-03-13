package com.lj.iot.device.config;

import com.lj.iot.device.aop.PermissionsAop;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author mz
 * @Date 2022/7/18
 * @since 1.0.0
 */
@Configuration
public class DeviceConfig {

    @Bean
    @ConditionalOnProperty(prefix = "permission", name = "enabled", havingValue = "true", matchIfMissing = true)
    public PermissionsAop permissionsAop() {
        return new PermissionsAop();
    }
}
