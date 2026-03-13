package com.lj.iot.device.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;

/**
 * 设备实体类
 * @author geliangbin
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("device")
public class Device implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 设备ID
     */
    private String id;

    /**
     * 批次
     */
    private String batchCode;

    /**
     * 产品ID
     */
    private String productId;

    /**
     * 设备秘钥
     */
    private String secret;

    /**
     * 是否导入emqx，用于mqtt连接鉴权
     */
    private Integer uploadEmqx;

    /**
     * 设备状态：0未激活，1已激活
     */
    private Integer status;

    /**
     * 激活时间
     */
    private Date activationTime;

    /**
     * 设备版本
     */
    private String version;

    /**
     * 创建时间，默认为当前时间
     */
    private Date createTime;

    /**
     * 更新时间，默认为当前时间
     */
    private Date updateTime;

    /**
     * 是否设置
     */
    private Integer isSetting;

    /**
     * 设置编号
     */
    private Integer settingNumber;


    private String appId;
}
