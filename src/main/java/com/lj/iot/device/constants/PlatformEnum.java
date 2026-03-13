package com.lj.iot.device.constants;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author ykl
 * @since 2024/2/26
 */
@Getter
@AllArgsConstructor
public enum PlatformEnum {

    //当前业务线app ip
    APP_ID("hotel", "酒店");
    private String code;
    private String desc;

}
