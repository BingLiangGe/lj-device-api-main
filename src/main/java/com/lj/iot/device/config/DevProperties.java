package com.lj.iot.device.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * @author ykl
 * @since 2024/2/27
 */
@Data
@Component
@ConfigurationProperties(prefix = "lj.hotel-app-api")
public class DevProperties {

    private String musicOrderNotifyUrl;
    private String mqttHost;

}
