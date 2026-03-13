package com.lj.iot.device.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 平台设备扩展信息表
 * </p>
 *
 * @author tyj
 * @since 2024-04-10
 */
@Builder
@Getter
@Setter
@TableName("plat_device_ext")
public class PlatDeviceExt implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 平台设备id，一对一关系
     */
    private Integer platDeviceId;

    /**
     * 设备ID
     */
    private String deviceId;

    /**
     * 家ID
     */
    private Long homeId;

    /**
     * 房间ID
     */
    private Long roomId;

    /**
     * 手机号
     */
    private String phoneNumber;

    /**
     * 房间名称
     */
    private String roomName;

    /**
     * 所在用户名称
     */
    private String userName;
}
