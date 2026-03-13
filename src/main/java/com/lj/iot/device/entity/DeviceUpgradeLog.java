package com.lj.iot.device.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;

/**
 * 设备升级日志实体类
 * @author geliangbin
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("device_upgrade_log")
public class DeviceUpgradeLog implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * ID
     */
    private Long id;

    /**
     * 产品ID
     */
    private String productId;

    /**
     * 设备ID
     */
    private String deviceId;

    /**
     * 旧版本
     */
    private String oldVersion;

    /**
     * 新版本
     */
    private String newVersion;

    /**
     * 计划开始时间
     */
    private Date startTime;

    /**
     * 计划结束时间
     */
    private Date endTime;

    /**
     * 状态：
     * 0 - 未开始
     * 1 - 升级中
     * 2 - 升级成功
     * 3 - 升级失败
     */
    private Integer status;

    /**
     * 创建时间，默认为当前时间
     */
    private Date createTime;

    /**
     * 更新时间，默认为当前时间
     */
    private Date updateTime;

    /**
     * 应用ID，默认为1
     */
    private String appId;
}
